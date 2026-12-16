
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;

public class RoomAllocation extends JFrame {

    private JComboBox<String> studentBox;
    private JComboBox<String> roomBox;
    private JTextField dateField;
    private JTable allocationTable;
    private DefaultTableModel model;

    public RoomAllocation() {

        setTitle("Room Allocation");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));

        studentBox = new JComboBox<>();
        roomBox = new JComboBox<>();
        dateField = new JTextField(LocalDate.now().toString());

        formPanel.add(new JLabel("Select Student:"));
        formPanel.add(studentBox);

        formPanel.add(new JLabel("Select Room:"));
        formPanel.add(roomBox);

        formPanel.add(new JLabel("Allocation Date:"));
        formPanel.add(dateField);

        JButton allocateButton = new JButton("ALLOCATE ROOM");
        JButton cancelButton = new JButton("CANCEL ALLOCATION");
        JButton refreshButton = new JButton("REFRESH");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(allocateButton);
        buttonPanel.add(cancelButton);
        buttonPanel.add(refreshButton);

        model = new DefaultTableModel(
                new String[]{"Allocation ID", "Student ID", "Student Name",
                        "Room ID", "Room Number", "Allocation Date"}, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        allocationTable = new JTable(model);
        allocationTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(allocationTable), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(buttonPanel, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        allocateButton.addActionListener(e -> allocateRoom());
        cancelButton.addActionListener(e -> cancelAllocation());
        refreshButton.addActionListener(e -> refreshData());

        add(panel);

        loadStudents();
        loadRooms();
        loadAllocations();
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

    private void loadRooms() {

        roomBox.removeAllItems();

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(
                    "SELECT room_id, room_number, available_beds " +
                    "FROM room WHERE available_beds > 0");

            while (rs.next()) {
                roomBox.addItem(
                        rs.getInt("room_id") + " - " +
                        rs.getString("room_number") + " (Beds: " +
                        rs.getInt("available_beds") + ")");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void allocateRoom() {

        if (studentBox.getSelectedItem() == null ||
                roomBox.getSelectedItem() == null) {

            JOptionPane.showMessageDialog(this,
                    "Please add students and available rooms first!");
            return;
        }

        try {
            Date allocationDate = Date.valueOf(dateField.getText());

            int studentId = Integer.parseInt(
                    studentBox.getSelectedItem().toString().split(" - ")[0]);

            int roomId = Integer.parseInt(
                    roomBox.getSelectedItem().toString().split(" - ")[0]);

            try (Connection con = DBConnection.getConnection()) {

                if (con == null) return;

                con.setAutoCommit(false);

                try {
                    PreparedStatement studentLock = con.prepareStatement(
                            "SELECT student_id FROM student WHERE student_id=? FOR UPDATE");

                    studentLock.setInt(1, studentId);

                    ResultSet studentRow = studentLock.executeQuery();

                    if (!studentRow.next()) {
                        con.rollback();
                        JOptionPane.showMessageDialog(this,
                                "Student not found!");
                        return;
                    }

                    PreparedStatement studentCheck = con.prepareStatement(
                            "SELECT allocation_id FROM allocation WHERE student_id=?");

                    studentCheck.setInt(1, studentId);

                    ResultSet studentResult = studentCheck.executeQuery();

                    if (studentResult.next()) {
                        con.rollback();
                        JOptionPane.showMessageDialog(this,
                                "This student already has a room allocated!");
                        return;
                    }

                    PreparedStatement check = con.prepareStatement(
                            "SELECT available_beds FROM room WHERE room_id=? FOR UPDATE");

                    check.setInt(1, roomId);

                    ResultSet rs = check.executeQuery();

                    if (!rs.next() || rs.getInt("available_beds") <= 0) {
                        con.rollback();
                        JOptionPane.showMessageDialog(this,
                                "No beds available!");
                        return;
                    }

                    PreparedStatement insert = con.prepareStatement(
                            "INSERT INTO allocation " +
                            "(student_id, room_id, allocation_date) VALUES (?, ?, ?)");

                    insert.setInt(1, studentId);
                    insert.setInt(2, roomId);
                    insert.setDate(3, allocationDate);
                    insert.executeUpdate();

                    PreparedStatement update = con.prepareStatement(
                            "UPDATE room SET available_beds=available_beds-1 WHERE room_id=?");

                    update.setInt(1, roomId);
                    update.executeUpdate();

                    con.commit();

                    JOptionPane.showMessageDialog(this,
                            "Room Allocated Successfully!");

                    refreshData();

                } catch (SQLException e) {
                    con.rollback();
                    throw e;
                }
            }

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this,
                    "Date format must be YYYY-MM-DD!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Allocation Failed: " + e.getMessage());
        }
    }

    private void cancelAllocation() {

        int row = allocationTable.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select an allocation first!");
            return;
        }

        int allocationId = Integer.parseInt(
                model.getValueAt(row, 0).toString());

        int roomId = Integer.parseInt(
                model.getValueAt(row, 3).toString());

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to cancel this allocation?",
                "Confirm Cancellation",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) return;

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            con.setAutoCommit(false);

            try {
                PreparedStatement check = con.prepareStatement(
                        "SELECT room_id FROM allocation WHERE allocation_id=?");

                check.setInt(1, allocationId);

                ResultSet rs = check.executeQuery();

                if (!rs.next()) {
                    con.rollback();
                    JOptionPane.showMessageDialog(this,
                            "Allocation not found!");
                    return;
                }

                PreparedStatement roomLock = con.prepareStatement(
                        "SELECT room_id FROM room WHERE room_id=? FOR UPDATE");

                roomLock.setInt(1, roomId);

                ResultSet roomResult = roomLock.executeQuery();

                if (!roomResult.next()) {
                    con.rollback();
                    JOptionPane.showMessageDialog(this,
                            "Room not found!");
                    return;
                }

                PreparedStatement delete = con.prepareStatement(
                        "DELETE FROM allocation WHERE allocation_id=?");

                delete.setInt(1, allocationId);
                delete.executeUpdate();

                PreparedStatement update = con.prepareStatement(
                        "UPDATE room SET available_beds = " +
                        "LEAST(capacity, available_beds + 1) WHERE room_id=?");

                update.setInt(1, roomId);
                update.executeUpdate();

                con.commit();

                JOptionPane.showMessageDialog(this,
                        "Allocation Cancelled Successfully!");

                refreshData();

            } catch (SQLException e) {
                con.rollback();
                throw e;
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Cancellation Failed: " + e.getMessage());
        }
    }

    private void loadAllocations() {

        model.setRowCount(0);

        String sql = "SELECT a.allocation_id, a.student_id, s.name, " +
                "a.room_id, r.room_number, a.allocation_date " +
                "FROM allocation a " +
                "JOIN student s ON a.student_id=s.student_id " +
                "JOIN room r ON a.room_id=r.room_id " +
                "ORDER BY a.allocation_id DESC";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {

                while (rs.next()) {
                    model.addRow(new Object[]{
                            rs.getInt("allocation_id"),
                            rs.getInt("student_id"),
                            rs.getString("name"),
                            rs.getInt("room_id"),
                            rs.getString("room_number"),
                            rs.getDate("allocation_date")
                    });
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void refreshData() {
        loadStudents();
        loadRooms();
        loadAllocations();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new RoomAllocation().setVisible(true));
    }
}
