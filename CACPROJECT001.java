import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class CACPROJECT001 extends Frame implements ActionListener {
    Label heading, nameLabel, rollLabel, deptLabel, mobileLabel, emailLabel, footer;
    TextField nameInput, rollInput;
    Label deptValue, mobileValue, emailValue;
    Button searchButton, clearButton, adminButton;

    ArrayList<Student> studentList = new ArrayList<>();

    CACPROJECT001() {
        setTitle("CACPROJECT001 - Student Management System");
        setSize(650, 450);
        setLayout(null);
        setBackground(Color.LIGHT_GRAY);

        heading = new Label("Student Management System");
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        heading.setBounds(170, 40, 320, 30);
        add(heading);

        nameLabel = new Label("Student Name:");
        nameLabel.setBounds(50, 100, 100, 30);
        add(nameLabel);

        nameInput = new TextField();
        nameInput.setBounds(160, 100, 150, 30);
        add(nameInput);

        rollLabel = new Label("Roll Number:");
        rollLabel.setBounds(330, 100, 100, 30);
        add(rollLabel);

        rollInput = new TextField();
        rollInput.setBounds(430, 100, 120, 30);
        add(rollInput);

        searchButton = new Button("Search");
        searchButton.setBounds(150, 150, 80, 30);
        searchButton.addActionListener(this);
        add(searchButton);

        clearButton = new Button("Clear");
        clearButton.setBounds(250, 150, 80, 30);
        clearButton.addActionListener(this);
        add(clearButton);

        adminButton = new Button("Admin");
        adminButton.setBounds(350, 150, 80, 30);
        adminButton.addActionListener(this);
        add(adminButton);

        deptLabel = new Label("Department:");
        deptLabel.setBounds(50, 200, 100, 30);
        add(deptLabel);

        deptValue = new Label("-");
        deptValue.setBounds(160, 200, 300, 30);
        add(deptValue);

        mobileLabel = new Label("Mobile No:");
        mobileLabel.setBounds(50, 240, 100, 30);
        add(mobileLabel);

        mobileValue = new Label("-");
        mobileValue.setBounds(160, 240, 300, 30);
        add(mobileValue);

        emailLabel = new Label("Email:");
        emailLabel.setBounds(50, 280, 100, 30);
        add(emailLabel);

        emailValue = new Label("-");
        emailValue.setBounds(160, 280, 300, 30);
        add(emailValue);

        footer = new Label("Developed by: Abinash Jena | Guided by: Satya Sagar Sahoo");
        footer.setBounds(120, 380, 400, 30);
        add(footer);

        populateStudentData();

        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    void populateStudentData() {
        studentList.add(new Student("Abinash Jena", "CSE001", "Computer Science", "9876543210", "abinash@univ.edu"));
        studentList.add(new Student("Rahul Das", "ECE001", "Electronics", "9765432101", "rahul@univ.edu"));
        studentList.add(new Student("Priya Singh", "ME001", "Mechanical", "9123456780", "priya@univ.edu"));
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchButton) {
            String nameKey = nameInput.getText().trim().toLowerCase();
            String rollKey = rollInput.getText().trim().toLowerCase();

            Student found = null;
            for (Student s : studentList) {
                if (s.name.toLowerCase().equals(nameKey) || s.roll.toLowerCase().equals(rollKey)) {
                    found = s;
                    break;
                }
            }

            if (found != null) {
                deptValue.setText(found.department);
                mobileValue.setText(found.mobile);
                emailValue.setText(found.email);
            } else {
                deptValue.setText("Not Found");
                mobileValue.setText("-");
                emailValue.setText("-");
            }
        } else if (e.getSource() == clearButton) {
            nameInput.setText("");
            rollInput.setText("");
            deptValue.setText("-");
            mobileValue.setText("-");
            emailValue.setText("-");
        } else if (e.getSource() == adminButton) {
            new AdminWindow(this);
        }
    }

    void addStudent(Student s) {
        studentList.add(s);
    }

    public static void main(String[] args) {
        new CACPROJECT001();
    }
}

class AdminWindow extends Frame implements ActionListener {
    TextField nameField, rollField, deptField, mobileField, emailField;
    Button addButton, closeButton;
    CACPROJECT001 mainApp;

    AdminWindow(CACPROJECT001 app) {
        this.mainApp = app;

        setTitle("Admin - Add Student");
        setSize(400, 350);
        setLayout(null);
        setBackground(Color.WHITE);

        Label nameL = new Label("Name:");
        nameL.setBounds(50, 50, 100, 25);
        add(nameL);

        nameField = new TextField();
        nameField.setBounds(160, 50, 180, 25);
        add(nameField);

        Label rollL = new Label("Roll No:");
        rollL.setBounds(50, 80, 100, 25);
        add(rollL);

        rollField = new TextField();
        rollField.setBounds(160, 80, 180, 25);
        add(rollField);

        Label deptL = new Label("Department:");
        deptL.setBounds(50, 110, 100, 25);
        add(deptL);

        deptField = new TextField();
        deptField.setBounds(160, 110, 180, 25);
        add(deptField);

        Label mobileL = new Label("Mobile:");
        mobileL.setBounds(50, 140, 100, 25);
        add(mobileL);

        mobileField = new TextField();
        mobileField.setBounds(160, 140, 180, 25);
        add(mobileField);

        Label emailL = new Label("Email:");
        emailL.setBounds(50, 170, 100, 25);
        add(emailL);

        emailField = new TextField();
        emailField.setBounds(160, 170, 180, 25);
        add(emailField);

        addButton = new Button("Add Student");
        addButton.setBounds(80, 220, 100, 30);
        addButton.addActionListener(this);
        add(addButton);

        closeButton = new Button("Close");
        closeButton.setBounds(200, 220, 100, 30);
        closeButton.addActionListener(this);
        add(closeButton);

        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            String name = nameField.getText().trim();
            String roll = rollField.getText().trim();
            String dept = deptField.getText().trim();
            String mobile = mobileField.getText().trim();
            String email = emailField.getText().trim();

            if (!name.isEmpty() && !roll.isEmpty()) {
                Student s = new Student(name, roll, dept, mobile, email);
                mainApp.addStudent(s);
                clearFields();
                showMessage("Student added!");
            } else {
                showMessage("Name and Roll No. are required!");
            }
        } else if (e.getSource() == closeButton) {
            dispose();
        }
    }

    void clearFields() {
        nameField.setText("");
        rollField.setText("");
        deptField.setText("");
        mobileField.setText("");
        emailField.setText("");
    }

    void showMessage(String msg) {
        Dialog d = new Dialog(this, "Message", true);
        d.setLayout(new FlowLayout());
        d.setSize(250, 100);
        Label l = new Label(msg);
        Button b = new Button("OK");
        b.addActionListener(e -> d.dispose());
        d.add(l);
        d.add(b);
        d.setVisible(true);
    }
}

class Student {
    String name, roll, department, mobile, email;

    Student(String name, String roll, String department, String mobile, String email) {
        this.name = name;
        this.roll = roll;
        this.department = department;
        this.mobile = mobile;
        this.email = email;
    }
}
