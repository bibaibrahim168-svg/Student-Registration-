
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.GridLayout;

public class StudentsPanel extends JFrame {

    private JPanel mainPanel;
    private JTable studentTable;
    private JButton addNewButton;
    private JButton deleteButton;
    private JButton editButton;

    private DefaultTableModel model;
    private int nextId = 1;

    public StudentsPanel() {

        setTitle("Student Registration");
        setSize(800, 600);
        setContentPane(mainPanel);

        String[] columnNames = {
                "ID", "Name", "Age", "Email", "Phone"
        };

        model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        studentTable.setModel(model);

        studentTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );


        model.addRow(new Object[]{nextId++, "Ahmed Mohamed", 22, "ahmed@gmail.com", "01012345678"});
        model.addRow(new Object[]{nextId++, "Sara Ali", 21, "sara@gmail.com", "01123456789"});
        model.addRow(new Object[]{nextId++, "Omar Hassan", 23, "omar@gmail.com", "01234567890"});
        model.addRow(new Object[]{nextId++, "Mariam Adel", 20, "mariam@gmail.com", "01098765432"});
        model.addRow(new Object[]{nextId++, "Youssef Khaled", 24, "youssef@gmail.com", "01198765432"});
        model.addRow(new Object[]{nextId++, "Nour Ibrahim", 22, "nour@gmail.com", "01298765432"});
        model.addRow(new Object[]{nextId++, "Salma Mostafa", 21, "salma@gmail.com", "01055556666"});
        model.addRow(new Object[]{nextId++, "Amr Samir", 25, "amr@gmail.com", "01155556666"});
        model.addRow(new Object[]{nextId++, "Hana Mahmoud", 19, "hana@gmail.com", "01255556666"});
        model.addRow(new Object[]{nextId++, "Karim Tarek", 23, "karim@gmail.com", "01044445555"});


        addNewButton.addActionListener(e -> addStudent());


        editButton.addActionListener(e -> editStudent());


        deleteButton.addActionListener(e -> deleteStudent());

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }


    private void addStudent() {

        Object[] data = showStudentDialog("Add New Student", null);

        if (data != null) {

            model.addRow(new Object[]{
                    nextId++,
                    data[0],
                    data[1],
                    data[2],
                    data[3]
            });

            JOptionPane.showMessageDialog(
                    this,
                    "Student added successfully!"
            );
        }
    }


    private void editStudent() {

        int selectedRow = studentTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a student first!"
            );

            return;
        }

        int row = studentTable.convertRowIndexToModel(selectedRow);

        Object[] oldData = {
                model.getValueAt(row, 1),
                model.getValueAt(row, 2),
                model.getValueAt(row, 3),
                model.getValueAt(row, 4)
        };

        Object[] newData = showStudentDialog(
                "Edit Student",
                oldData
        );

        if (newData != null) {

            model.setValueAt(newData[0], row, 1);
            model.setValueAt(newData[1], row, 2);
            model.setValueAt(newData[2], row, 3);
            model.setValueAt(newData[3], row, 4);

            JOptionPane.showMessageDialog(
                    this,
                    "Student updated successfully!"
            );
        }
    }


    private void deleteStudent() {

        int selectedRow = studentTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a student first!"
            );

            return;
        }

        int row = studentTable.convertRowIndexToModel(selectedRow);

        String studentName =
                model.getValueAt(row, 1).toString();

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete " + studentName + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {

            model.removeRow(row);

            JOptionPane.showMessageDialog(
                    this,
                    "Student deleted successfully!"
            );
        }
    }


    private Object[] showStudentDialog(
            String title,
            Object[] oldData
    ) {

        JTextField nameField = new JTextField(
                oldData == null ? "" : oldData[0].toString()
        );

        JTextField ageField = new JTextField(
                oldData == null ? "" : oldData[1].toString()
        );

        JTextField emailField = new JTextField(
                oldData == null ? "" : oldData[2].toString()
        );

        JTextField phoneField = new JTextField(
                oldData == null ? "" : oldData[3].toString()
        );

        JPanel panel = new JPanel(
                new GridLayout(4, 2, 5, 10)
        );

        panel.add(new JLabel("Name:"));
        panel.add(nameField);

        panel.add(new JLabel("Age:"));
        panel.add(ageField);

        panel.add(new JLabel("Email:"));
        panel.add(emailField);

        panel.add(new JLabel("Phone:"));
        panel.add(phoneField);

        while (true) {

            int result = JOptionPane.showConfirmDialog(
                    this,
                    panel,
                    title,
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if (result != JOptionPane.OK_OPTION) {
                return null;
            }

            String name = nameField.getText().trim();
            String age = ageField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();

            if (name.isEmpty() || age.isEmpty()
                    || email.isEmpty() || phone.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please fill in all fields!"
                );

                continue;
            }

            try {

                int ageNumber = Integer.parseInt(age);

                if (ageNumber <= 0) {
                    throw new NumberFormatException();
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter a valid age!"
                );

                ageField.requestFocus();
                continue;
            }

            return new Object[]{
                    name,
                    age,
                    email,
                    phone
            };
        }
    }
}
