import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class StudentFrame extends JFrame {
    private final StudentDAO dao = new StudentDAO();
    private final DefaultTableModel model = new DefaultTableModel(new Object[]{"ID","Name","Age","Course","Grade"}, 0);
    private final JTable table = new JTable(model);
    private final JTextField nameField = new JTextField(12);
    private final JTextField ageField = new JTextField(5);
    private final JTextField courseField = new JTextField(8);
    private final JTextField gradeField = new JTextField(5);
    private final JTextField searchField = new JTextField(10);

    public StudentFrame() {
        setTitle("Student Management System - Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Top panel with form inputs
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
        form.add(new JLabel("Name:"));   form.add(nameField);
        form.add(new JLabel("Age:"));    form.add(ageField);
        form.add(new JLabel("Course:")); form.add(courseField);
        form.add(new JLabel("Grade:"));  form.add(gradeField);

        JButton addBtn = new JButton(new AbstractAction("Add") {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Student s = new Student(nameField.getText().trim(),
                            Integer.parseInt(ageField.getText().trim()),
                            courseField.getText().trim(),
                            gradeField.getText().trim());
                    if (dao.addStudent(s)) {
                        JOptionPane.showMessageDialog(StudentFrame.this, "Student added");
                        loadData();
                        clearForm();
                    } else {
                        JOptionPane.showMessageDialog(StudentFrame.this, "Failed to add", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(StudentFrame.this, "Invalid age", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        JButton updateBtn = new JButton(new AbstractAction("Update") {
            @Override
            public void actionPerformed(ActionEvent e) {
                int row = table.getSelectedRow();
                if (row == -1) { JOptionPane.showMessageDialog(StudentFrame.this, "Select a row to update"); return; }
                try {
                    int id = (Integer) model.getValueAt(row, 0);
                    Student s = new Student(id,
                            nameField.getText().trim(),
                            Integer.parseInt(ageField.getText().trim()),
                            courseField.getText().trim(),
                            gradeField.getText().trim());
                    if (dao.updateStudent(s)) {
                        JOptionPane.showMessageDialog(StudentFrame.this, "Updated");
                        loadData();
                        clearForm();
                    } else {
                        JOptionPane.showMessageDialog(StudentFrame.this, "Failed to update", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(StudentFrame.this, "Invalid age", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        JButton deleteBtn = new JButton(new AbstractAction("Delete") {
            @Override
            public void actionPerformed(ActionEvent e) {
                int row = table.getSelectedRow();
                if (row == -1) { JOptionPane.showMessageDialog(StudentFrame.this, "Select a row to delete"); return; }
                int id = (Integer) model.getValueAt(row, 0);
                if (dao.deleteStudent(id)) {
                    JOptionPane.showMessageDialog(StudentFrame.this, "Deleted");
                    loadData();
                    clearForm();
                } else {
                    JOptionPane.showMessageDialog(StudentFrame.this, "Failed to delete", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        JButton exportBtn = new JButton(new AbstractAction("Export CSV") {
            @Override
            public void actionPerformed(ActionEvent e) {
                List<Student> list = dao.getAllStudents();
                JFileChooser chooser = new JFileChooser();
                chooser.setSelectedFile(new java.io.File("students.csv"));
                if (chooser.showSaveDialog(StudentFrame.this) == JFileChooser.APPROVE_OPTION) {
                    boolean ok = ReportGenerator.exportStudentsToCSV(list, chooser.getSelectedFile().getAbsolutePath());
                    JOptionPane.showMessageDialog(StudentFrame.this, ok ? "Exported" : "Export failed");
                }
            }
        });

        JButton searchBtn = new JButton(new AbstractAction("Search") {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadData(searchField.getText().trim());
            }
        });

        form.add(addBtn); form.add(updateBtn); form.add(deleteBtn); form.add(exportBtn);
        form.add(new JLabel("Search:")); form.add(searchField); form.add(searchBtn);
        add(form, BorderLayout.NORTH);

        // Center table
        add(new JScrollPane(table), BorderLayout.CENTER);

        // On row select, load data to form
        table.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                int row = table.getSelectedRow();
                nameField.setText(model.getValueAt(row, 1).toString());
                ageField.setText(model.getValueAt(row, 2).toString());
                courseField.setText(model.getValueAt(row, 3).toString());
                gradeField.setText(model.getValueAt(row, 4).toString());
            }
        });

        loadData();
    }

    private void loadData() {
        model.setRowCount(0);
        for (Student s : dao.getAllStudents()) {
            model.addRow(new Object[]{s.getId(), s.getName(), s.getAge(), s.getCourse(), s.getGrade()});
        }
    }

    private void loadData(String keyword) {
        model.setRowCount(0);
        List<Student> list = keyword == null || keyword.isEmpty() ? dao.getAllStudents() : dao.searchStudents(keyword);
        for (Student s : list) {
            model.addRow(new Object[]{s.getId(), s.getName(), s.getAge(), s.getCourse(), s.getGrade()});
        }
    }

    private void clearForm() {
        nameField.setText(""); ageField.setText(""); courseField.setText(""); gradeField.setText("");
    }
}
