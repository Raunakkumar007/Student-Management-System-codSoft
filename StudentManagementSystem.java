import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;

public class StudentManagementSystem extends JFrame {

    JTextField rollField, nameField, gradeField;
    DefaultTableModel model;
    JTable table;

    Color bgColor = new Color(45, 52, 54);
    Color btnColor = new Color(0, 184, 148);

    public StudentManagementSystem() {

        setTitle("Student Management System");
        setSize(700,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ===== HEADER =====

        JLabel title = new JLabel("STUDENT MANAGEMENT SYSTEM", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(bgColor);
        title.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        add(title, BorderLayout.NORTH);

        // ===== INPUT PANEL =====

        JPanel panel = new JPanel(new GridLayout(3,2,15,15));
        panel.setBorder(BorderFactory.createTitledBorder("Student Details"));
        panel.setBackground(Color.WHITE);

        JLabel l1 = new JLabel("Roll Number");
        JLabel l2 = new JLabel("Name");
        JLabel l3 = new JLabel("Grade");

        rollField = new JTextField();
        nameField = new JTextField();
        gradeField = new JTextField();

        panel.add(l1);
        panel.add(rollField);
        panel.add(l2);
        panel.add(nameField);
        panel.add(l3);
        panel.add(gradeField);

        // ===== BUTTON PANEL =====

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(Color.WHITE);

        JButton addBtn = createButton("Add");
        JButton updateBtn = createButton("Update");
        JButton deleteBtn = createButton("Delete");
        JButton searchBtn = createButton("Search");

        btnPanel.add(addBtn);
        btnPanel.add(updateBtn);
        btnPanel.add(deleteBtn);
        btnPanel.add(searchBtn);

        // ===== TABLE =====

        model = new DefaultTableModel();
        model.addColumn("Roll");
        model.addColumn("Name");
        model.addColumn("Grade");

        table = new JTable(model);
        table.setRowHeight(25);
        table.setFont(new Font("Arial",Font.PLAIN,14));

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Arial",Font.BOLD,15));
        header.setBackground(new Color(52,73,94));
        header.setForeground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(table);

        // ===== CENTER PANEL =====

        JPanel center = new JPanel(new BorderLayout());
        center.add(panel,BorderLayout.NORTH);
        center.add(scroll,BorderLayout.CENTER);

        add(center,BorderLayout.CENTER);
        add(btnPanel,BorderLayout.SOUTH);

        // ===== BUTTON ACTIONS =====

        addBtn.addActionListener(e -> addStudent());
        updateBtn.addActionListener(e -> updateStudent());
        deleteBtn.addActionListener(e -> deleteStudent());
        searchBtn.addActionListener(e -> searchStudent());

        // ===== TABLE CLICK =====

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {

                int row = table.getSelectedRow();

                rollField.setText(model.getValueAt(row,0).toString());
                nameField.setText(model.getValueAt(row,1).toString());
                gradeField.setText(model.getValueAt(row,2).toString());
            }
        });
    }

    // ===== BUTTON DESIGN =====

    JButton createButton(String text){

        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setBackground(btnColor);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial",Font.BOLD,14));
        btn.setPreferredSize(new Dimension(120,35));

        return btn;
    }

    // ===== ADD =====

    void addStudent(){

        String roll = rollField.getText();
        String name = nameField.getText();
        String grade = gradeField.getText();

        if(roll.isEmpty() || name.isEmpty() || grade.isEmpty()){
            JOptionPane.showMessageDialog(this,"Fill all fields");
            return;
        }

        model.addRow(new Object[]{roll,name,grade});
        clearFields();
    }

    // ===== UPDATE =====

    void updateStudent(){

        int row = table.getSelectedRow();

        if(row<0){
            JOptionPane.showMessageDialog(this,"Select student first");
            return;
        }

        model.setValueAt(rollField.getText(),row,0);
        model.setValueAt(nameField.getText(),row,1);
        model.setValueAt(gradeField.getText(),row,2);

        clearFields();
    }

    // ===== DELETE =====

    void deleteStudent(){

        int row = table.getSelectedRow();

        if(row<0){
            JOptionPane.showMessageDialog(this,"Select student first");
            return;
        }

        model.removeRow(row);
        clearFields();
    }

    // ===== SEARCH =====

    void searchStudent(){

        String roll = rollField.getText();

        for(int i=0;i<table.getRowCount();i++){

            if(table.getValueAt(i,0).toString().equals(roll)){

                table.setRowSelectionInterval(i,i);
                return;
            }
        }

        JOptionPane.showMessageDialog(this,"Student not found");
    }

    // ===== CLEAR =====

    void clearFields(){

        rollField.setText("");
        nameField.setText("");
        gradeField.setText("");
    }

    public static void main(String[] args) {

        new StudentManagementSystem().setVisible(true);
    }
}