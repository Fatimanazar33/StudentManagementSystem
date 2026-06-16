package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import manager.StudentManager;
import model.Student;

public class ViewStudentsFrame extends JFrame {

    JTable table;

    public ViewStudentsFrame() {

        setTitle("View Students");
        setSize(750, 450);
        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(13, 27, 62));

        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("Roll No");
        model.addColumn("Name");
        model.addColumn("Department");
        model.addColumn("CGPA");

        // Add student data
        for (Student s : StudentManager.instance.getAllStudents()) {

            model.addRow(new Object[]{
                    s.getRollNo(),
                    s.getName(),
                    s.getDepartment(),
                    s.getCgpa()
            });
        }

        table = new JTable(model);

        table.setRowHeight(30);
        table.setFont(new Font("Arial", Font.PLAIN, 14));

        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 15));

        table.getTableHeader().setBackground(
                new Color(21, 101, 192));

        table.getTableHeader().setForeground(
                Color.WHITE);

        table.setSelectionBackground(
                new Color(100, 149, 237));

        table.setGridColor(Color.LIGHT_GRAY);

        JScrollPane pane = new JScrollPane(table);

        JLabel heading = new JLabel("Student Records");
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(Color.WHITE);
        heading.setHorizontalAlignment(SwingConstants.CENTER);

        setLayout(new BorderLayout());

        add(heading, BorderLayout.NORTH);
        add(pane, BorderLayout.CENTER);

        setVisible(true);
    }
}