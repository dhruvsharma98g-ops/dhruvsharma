
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class StudentManagement extends JFrame {

    JTextField nameField, emailField, phoneField, courseField, addressField;
    JTable table;
    DefaultTableModel model;

    public StudentManagement() {

        setTitle("Student Management");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));

        nameField = new JTextField();
        emailField = new JTextField();
        phoneField = new JTextField();
        courseField = new JTextField();
        addressField = new JTextField();

        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Email:"));
        formPanel.add(emailField);

        formPanel.add(new JLabel("Phone:"));
        formPanel.add(phoneField);

        formPanel.add(new JLabel("Course:"));
        formPanel.add(courseField);

        formPanel.add(new JLabel("Address:"));
        formPanel.add(addressField);

        JButton addButton = new JButton("Add Student");
        JButton updateButton = new JButton("Update Student");
        JButton deleteButton = new JButton("Delete Student");
        JButton refreshButton = new JButton("Refresh");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);

        model = new DefaultTableModel(
                new String[]{"ID", "Name", "Email", "Phone", "Course", "Address"}, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(table);

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        addButton.addActionListener(e -> addStudent());
        updateButton.addActionListener(e -> updateStudent());
        deleteButton.addActionListener(e -> deleteStudent());
        refreshButton.addActionListener(e -> loadStudents());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                fillFields();
            }
        });

        add(mainPanel);

        loadStudents();
    }

    private void addStudent() {

        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String course = courseField.getText().trim();
        String address = addressField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name is required!");
            return;
        }

        String sql = "INSERT INTO student(name,email,phone,course,address) VALUES(?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, phone);
                ps.setString(4, course);
                ps.setString(5, address);

                ps.executeUpdate();
            }

            JOptionPane.showMessageDialog(this, "Student Added Successfully!");

            clearFields();
            loadStudents();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void fillFields() {

        int row = table.getSelectedRow();

        if (row == -1) return;

        nameField.setText(model.getValueAt(row, 1).toString());
        emailField.setText(String.valueOf(model.getValueAt(row, 2)));
        phoneField.setText(String.valueOf(model.getValueAt(row, 3)));
        courseField.setText(String.valueOf(model.getValueAt(row, 4)));
        addressField.setText(String.valueOf(model.getValueAt(row, 5)));
    }

    private void updateStudent() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student first!");
            return;
        }

        String name = nameField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name is required!");
            return;
        }

        int id = Integer.parseInt(model.getValueAt(row, 0).toString());

        String sql = "UPDATE student SET name=?, email=?, phone=?, course=?, address=? WHERE student_id=?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, name);
                ps.setString(2, emailField.getText().trim());
                ps.setString(3, phoneField.getText().trim());
                ps.setString(4, courseField.getText().trim());
                ps.setString(5, addressField.getText().trim());
                ps.setInt(6, id);

                ps.executeUpdate();
            }

            JOptionPane.showMessageDialog(this, "Student Updated Successfully!");

            clearFields();
            loadStudents();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Update Error: " + ex.getMessage());
        }
    }

    private void deleteStudent() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student!");
            return;
        }

        int id = Integer.parseInt(model.getValueAt(selectedRow, 0).toString());

        int confirm = JOptionPane.showConfirmDialog(
                this, "Delete selected student?", "Confirm",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String sql = "DELETE FROM student WHERE student_id=?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }

            JOptionPane.showMessageDialog(this, "Student Deleted Successfully!");

            clearFields();
            loadStudents();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Could not delete student: " + ex.getMessage());
        }
    }

    private void clearFields() {

        table.clearSelection();
        nameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        courseField.setText("");
        addressField.setText("");
    }

    private void loadStudents() {

        model.setRowCount(0);

        String sql = "SELECT * FROM student";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {

                while (rs.next()) {
                    model.addRow(new Object[]{
                            rs.getInt("student_id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("phone"),
                            rs.getString("course"),
                            rs.getString("address")
                    });
                }
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StudentManagement().setVisible(true);
        });
    }
}

