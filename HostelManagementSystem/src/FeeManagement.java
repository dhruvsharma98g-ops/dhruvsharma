
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;

public class FeeManagement extends JFrame {

    private JComboBox<String> studentBox;
    private JTextField amountField;
    private JTextField dateField;
    private JComboBox<String> statusBox;
    private JTable feeTable;
    private DefaultTableModel model;

    public FeeManagement() {

        setTitle("Fee Management");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(240, 244, 248));

        JLabel heading = new JLabel("FEE MANAGEMENT");
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setBounds(330, 15, 250, 35);
        panel.add(heading);

        JLabel studentLabel = new JLabel("Select Student:");
        studentLabel.setBounds(40, 75, 120, 25);
        panel.add(studentLabel);

        studentBox = new JComboBox<>();
        studentBox.setBounds(160, 75, 220, 30);
        panel.add(studentBox);

        JLabel amountLabel = new JLabel("Fee Amount:");
        amountLabel.setBounds(440, 75, 100, 25);
        panel.add(amountLabel);

        amountField = new JTextField();
        amountField.setBounds(550, 75, 220, 30);
        panel.add(amountField);

        JLabel dateLabel = new JLabel("Payment Date:");
        dateLabel.setBounds(40, 125, 120, 25);
        panel.add(dateLabel);

        dateField = new JTextField(LocalDate.now().toString());
        dateField.setBounds(160, 125, 220, 30);
        panel.add(dateField);

        JLabel statusLabel = new JLabel("Status:");
        statusLabel.setBounds(440, 125, 100, 25);
        panel.add(statusLabel);

        statusBox = new JComboBox<>(new String[]{"Paid", "Pending"});
        statusBox.setBounds(550, 125, 220, 30);
        panel.add(statusBox);

        JButton addButton = new JButton("ADD FEE");
        addButton.setBounds(40, 185, 130, 35);
        panel.add(addButton);

        JButton updateButton = new JButton("UPDATE FEE");
        updateButton.setBounds(190, 185, 130, 35);
        panel.add(updateButton);

        JButton deleteButton = new JButton("DELETE FEE");
        deleteButton.setBounds(340, 185, 130, 35);
        panel.add(deleteButton);

        JButton refreshButton = new JButton("REFRESH");
        refreshButton.setBounds(490, 185, 130, 35);
        panel.add(refreshButton);

        String[] columns = {
                "Fee ID", "Student ID", "Student Name",
                "Amount", "Payment Date", "Status"
        };

        model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        feeTable = new JTable(model);
        feeTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(feeTable);
        scrollPane.setBounds(40, 250, 810, 270);
        panel.add(scrollPane);

        addButton.addActionListener(e -> addFee());
        updateButton.addActionListener(e -> updateFee());
        deleteButton.addActionListener(e -> deleteFee());
        refreshButton.addActionListener(e -> loadFees());

        feeTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                fillFields();
            }
        });

        add(panel);

        loadStudents();
        loadFees();
    }

    private void loadStudents() {

        studentBox.removeAllItems();

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(
                    "SELECT student_id, name FROM student");

            while (rs.next()) {
                studentBox.addItem(
                        rs.getInt("student_id") + " - " +
                        rs.getString("name"));
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void addFee() {

        if (studentBox.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this,
                    "Please add a student first!");
            return;
        }

        try {
            int studentId = Integer.parseInt(
                    studentBox.getSelectedItem().toString().split(" - ")[0]);

            double amount = Double.parseDouble(amountField.getText());

            if (!Double.isFinite(amount) || amount <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Enter a valid fee amount!");
                return;
            }

            Date paymentDate = Date.valueOf(dateField.getText());
            String status = statusBox.getSelectedItem().toString();

            try (Connection con = DBConnection.getConnection()) {

                if (con == null) return;

                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO fee (student_id, amount, payment_date, status) VALUES (?, ?, ?, ?)");

                ps.setInt(1, studentId);
                ps.setDouble(2, amount);
                ps.setDate(3, paymentDate);
                ps.setString(4, status);

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this,
                        "Fee Added Successfully!");

                clearFields();
                loadFees();
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Enter a valid amount!");
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this,
                    "Date format must be YYYY-MM-DD!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Fee could not be added: " + e.getMessage());
        }
    }

    private void fillFields() {

        int row = feeTable.getSelectedRow();

        if (row == -1) return;

        String studentId = model.getValueAt(row, 1).toString();

        for (int i = 0; i < studentBox.getItemCount(); i++) {
            if (studentBox.getItemAt(i).startsWith(studentId + " - ")) {
                studentBox.setSelectedIndex(i);
                break;
            }
        }

        amountField.setText(model.getValueAt(row, 3).toString());
        dateField.setText(model.getValueAt(row, 4).toString());
        statusBox.setSelectedItem(model.getValueAt(row, 5).toString());
    }

    private void updateFee() {

        int row = feeTable.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a fee record first!");
            return;
        }

        try {
            int feeId = Integer.parseInt(
                    model.getValueAt(row, 0).toString());

            int studentId = Integer.parseInt(
                    studentBox.getSelectedItem().toString().split(" - ")[0]);

            double amount = Double.parseDouble(amountField.getText());

            if (!Double.isFinite(amount) || amount <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Enter a valid fee amount!");
                return;
            }

            Date paymentDate = Date.valueOf(dateField.getText());
            String status = statusBox.getSelectedItem().toString();

            try (Connection con = DBConnection.getConnection()) {

                if (con == null) return;

                PreparedStatement ps = con.prepareStatement(
                        "UPDATE fee SET student_id=?, amount=?, payment_date=?, status=? WHERE fee_id=?");

                ps.setInt(1, studentId);
                ps.setDouble(2, amount);
                ps.setDate(3, paymentDate);
                ps.setString(4, status);
                ps.setInt(5, feeId);

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this,
                        "Fee Updated Successfully!");

                clearFields();
                loadFees();
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Enter a valid amount!");
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this,
                    "Date format must be YYYY-MM-DD!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Update Failed: " + e.getMessage());
        }
    }

    private void deleteFee() {

        int row = feeTable.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a fee record first!");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this fee?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (choice != JOptionPane.YES_OPTION) return;

        int feeId = Integer.parseInt(
                model.getValueAt(row, 0).toString());

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM fee WHERE fee_id=?");

            ps.setInt(1, feeId);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Fee Deleted Successfully!");

            clearFields();
            loadFees();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Delete Failed: " + e.getMessage());
        }
    }

    private void clearFields() {
        feeTable.clearSelection();
        amountField.setText("");
        dateField.setText(LocalDate.now().toString());
        statusBox.setSelectedIndex(0);
    }

    private void loadFees() {

        model.setRowCount(0);

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                    "SELECT f.fee_id, f.student_id, s.name, f.amount, f.payment_date, f.status " +
                    "FROM fee f JOIN student s ON f.student_id = s.student_id " +
                    "ORDER BY f.fee_id DESC");

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("fee_id"),
                        rs.getInt("student_id"),
                        rs.getString("name"),
                        rs.getDouble("amount"),
                        rs.getDate("payment_date"),
                        rs.getString("status")
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new FeeManagement().setVisible(true));
    }
}
