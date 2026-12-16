
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class RoomManagement extends JFrame {

    JTextField roomNumberField, capacityField, rentField, bedsField;
    JTable table;
    DefaultTableModel model;

    public RoomManagement() {

        setTitle("Room Management");
        setSize(900, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        roomNumberField = new JTextField();
        capacityField = new JTextField();
        rentField = new JTextField();
        bedsField = new JTextField();

        formPanel.add(new JLabel("Room Number:"));
        formPanel.add(roomNumberField);

        formPanel.add(new JLabel("Capacity:"));
        formPanel.add(capacityField);

        formPanel.add(new JLabel("Rent:"));
        formPanel.add(rentField);

        formPanel.add(new JLabel("Available Beds:"));
        formPanel.add(bedsField);

        JButton addButton = new JButton("Add Room");
        JButton updateButton = new JButton("Update Room");
        JButton deleteButton = new JButton("Delete Room");
        JButton refreshButton = new JButton("Refresh");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);

        model = new DefaultTableModel(
                new String[]{"ID", "Room Number", "Capacity", "Rent", "Available Beds"}, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(new JScrollPane(table), BorderLayout.CENTER);

        addButton.addActionListener(e -> addRoom());
        updateButton.addActionListener(e -> updateRoom());
        deleteButton.addActionListener(e -> deleteRoom());
        refreshButton.addActionListener(e -> loadRooms());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                fillFields();
            }
        });

        add(mainPanel);

        loadRooms();
    }

    private void addRoom() {

        String roomNumber = roomNumberField.getText().trim();

        try {
            int capacity = Integer.parseInt(capacityField.getText().trim());
            double rent = Double.parseDouble(rentField.getText().trim());
            int beds = Integer.parseInt(bedsField.getText().trim());

            if (roomNumber.isEmpty() || capacity <= 0 || rent < 0 ||
                    beds < 0 || beds > capacity) {
                JOptionPane.showMessageDialog(this, "Please enter valid room details!");
                return;
            }

            String sql = "INSERT INTO room(room_number,capacity,rent,available_beds) VALUES(?,?,?,?)";

            try (Connection con = DBConnection.getConnection()) {

                if (con == null) return;

                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, roomNumber);
                    ps.setInt(2, capacity);
                    ps.setDouble(3, rent);
                    ps.setInt(4, beds);
                    ps.executeUpdate();
                }

                JOptionPane.showMessageDialog(this, "Room Added Successfully!");

                clearFields();
                loadRooms();
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Capacity, Rent and Beds must be numeric!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void fillFields() {

        int row = table.getSelectedRow();

        if (row == -1) return;

        roomNumberField.setText(model.getValueAt(row, 1).toString());
        capacityField.setText(model.getValueAt(row, 2).toString());
        rentField.setText(model.getValueAt(row, 3).toString());
        bedsField.setText(model.getValueAt(row, 4).toString());
    }

    private void updateRoom() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a room first!");
            return;
        }

        String roomNumber = roomNumberField.getText().trim();

        try {
            int capacity = Integer.parseInt(capacityField.getText().trim());
            double rent = Double.parseDouble(rentField.getText().trim());
            int beds = Integer.parseInt(bedsField.getText().trim());

            if (roomNumber.isEmpty() || capacity <= 0 || rent < 0 ||
                    beds < 0 || beds > capacity) {
                JOptionPane.showMessageDialog(this, "Please enter valid room details!");
                return;
            }

            int id = Integer.parseInt(model.getValueAt(row, 0).toString());

            String sql = "UPDATE room SET room_number=?, capacity=?, rent=?, available_beds=? WHERE room_id=?";

            try (Connection con = DBConnection.getConnection()) {

                if (con == null) return;

                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, roomNumber);
                    ps.setInt(2, capacity);
                    ps.setDouble(3, rent);
                    ps.setInt(4, beds);
                    ps.setInt(5, id);
                    ps.executeUpdate();
                }

                JOptionPane.showMessageDialog(this, "Room Updated Successfully!");

                clearFields();
                loadRooms();
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Capacity, Rent and Beds must be numeric!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Update Error: " + ex.getMessage());
        }
    }

    private void deleteRoom() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a room!");
            return;
        }

        int id = Integer.parseInt(model.getValueAt(selectedRow, 0).toString());

        int confirm = JOptionPane.showConfirmDialog(
                this, "Delete selected room?", "Confirm",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String sql = "DELETE FROM room WHERE room_id=?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }

            JOptionPane.showMessageDialog(this, "Room Deleted Successfully!");

            clearFields();
            loadRooms();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Could not delete room: " + ex.getMessage());
        }
    }

    private void clearFields() {

        table.clearSelection();
        roomNumberField.setText("");
        capacityField.setText("");
        rentField.setText("");
        bedsField.setText("");
    }

    private void loadRooms() {

        model.setRowCount(0);

        String sql = "SELECT * FROM room";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {

                while (rs.next()) {
                    model.addRow(new Object[]{
                            rs.getInt("room_id"),
                            rs.getString("room_number"),
                            rs.getInt("capacity"),
                            rs.getDouble("rent"),
                            rs.getInt("available_beds")
                    });
                }
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new RoomManagement().setVisible(true);
        });
    }
}
