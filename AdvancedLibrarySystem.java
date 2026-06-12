/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.advancedlibrarysystem;

/**
 *
 * @author HP
 */
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

// ---------------- ABSTRACTION ----------------
abstract class Person {
    String name;

    public Person(String name) {
        this.name = name;
    }

    abstract void displayRole();
}

// ---------------- INHERITANCE ----------------
class Student extends Person {
    String studentId;

    public Student(String name, String studentId) {
        super(name);
        this.studentId = studentId;
    }

    void displayRole() {
        System.out.println(name + " is a Student");
    }
}

// ---------------- COMPOSITION ----------------
class Author {
    String name;

    public Author(String name) {
        this.name = name;
    }
}

// ---------------- ENCAPSULATION ----------------
class Book {
    private String id, name, category, status;
    private Author author;

    public Book(String id, String name, Author author, String category, String status) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.category = category;
        this.status = status;
    }

    public String getName() {
        return name;
    }
}

// ---------------- AGGREGATION ----------------
class Library {
    ArrayList<Book> books;

    public Library(ArrayList<Book> books) {
        this.books = books;
    }
}

// ---------------- MAIN ----------------
public class AdvancedLibrarySystem extends JFrame {

    public AdvancedLibrarySystem() {

        setTitle("Advanced Library Management System");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(30, 30, 30));
        panel.setLayout(new BorderLayout());
        
        ImageIcon logo = new ImageIcon("library.png");
        JLabel imageLabel = new JLabel(logo);


        JLabel title = new JLabel("LIBRARY MANAGEMENT SYSTEM", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);

        JButton start = new JButton("Start System");
        start.setBackground(new Color(74, 144, 226));
        start.setForeground(Color.WHITE);
        start.setFont(new Font("Arial", Font.BOLD, 18));

        start.addActionListener(e -> {
            dispose();
            new Login();
        });

        panel.add(imageLabel, BorderLayout.NORTH);
        panel.add(title, BorderLayout.CENTER);
        panel.add(start, BorderLayout.SOUTH);

        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        new AdvancedLibrarySystem();
    }
}

// ---------------- LOGIN ----------------
class Login extends JFrame implements ActionListener {

    JTextField user;
    JPasswordField pass;

    public Login() {

        setTitle("Login");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2, 10, 10));

        getContentPane().setBackground(new Color(245, 245, 245));

        JLabel title = new JLabel("Admin Login", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        user = new JTextField();
        pass = new JPasswordField();

        JButton login = new JButton("Login");
        JButton forgot = new JButton("Forgot Password");

        login.setBackground(new Color(74, 144, 226));
        login.setForeground(Color.WHITE);

        login.addActionListener(this);

        forgot.addActionListener(e ->
                JOptionPane.showMessageDialog(this,
                        "Default Username: admin\nPassword: admin123"));

        add(title);
        add(new JLabel());

        add(new JLabel("Username"));
        add(user);

        add(new JLabel("Password"));
        add(pass);

        add(login);
        add(forgot);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (user.getText().equals("admin") &&
                new String(pass.getPassword()).equals("admin123")) {

            dispose();
            new Dashboard();

        } else {
            JOptionPane.showMessageDialog(this, "Invalid Login!");
        }
    }
}

// ---------------- DASHBOARD ----------------
class Dashboard extends JFrame {

    JLabel clock;

    public Dashboard() {

        setTitle("Dashboard");
        setSize(900, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel sidebar = new JPanel();
        sidebar.setLayout(new GridLayout(10, 1, 5, 5));
        sidebar.setBackground(new Color(30, 30, 30));

        JPanel main = new JPanel();
        main.setLayout(new BorderLayout());
        main.setBackground(new Color(245, 245, 245));

        JLabel heading = new JLabel("Library Dashboard", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 26));

        JPanel stats = new JPanel(new GridLayout(2, 2, 10, 10));

        stats.add(createCard("Total Books", "150"));
        stats.add(createCard("Issued Books", "40"));
        stats.add(createCard("Students", "80"));
        stats.add(createCard("Available Books", "110"));

        clock = new JLabel();
        clock.setHorizontalAlignment(JLabel.CENTER);

        Timer t = new Timer(1000, e -> {
            clock.setText("Date & Time: " + new java.util.Date());
        });
        t.start();

        String[] options = {
                "Manage Books",
                "Manage Students",
                "Search Books",
                "Issue Return",
                "Fine Management",
                "Reports",
                "Settings",
                "About",
                "Dark Mode",
                "Light Mode",
                "Logout"
        };

        for (String op : options) {

            ImageIcon bookIcon = new ImageIcon("book.png");
            JButton btn = new JButton(op, bookIcon);
            btn.setBackground(new Color(74, 144, 226));
            btn.setForeground(Color.WHITE);

            btn.addActionListener(e -> {

                switch (op) {
                    case "Manage Books" -> new ManageBooks();
                    case "Manage Students" -> new ManageStudents();
                    case "Search Books" -> new SearchBooks();
                    case "Issue Return" -> new IssueReturn();
                    case "Fine Management" -> new FineManagement();
                    case "Reports" -> new Reports();
                    case "Settings" -> new Settings();
                    case "About" -> new About();

                    case "Dark Mode" -> {
                        getContentPane().setBackground(Color.DARK_GRAY);
                        main.setBackground(Color.DARK_GRAY);
                        JOptionPane.showMessageDialog(this,
                                "Dark Mode Enabled!");
                    }

                    case "Light Mode" -> {
                        getContentPane().setBackground(new Color(245,245,245));
                        main.setBackground(new Color(245,245,245));
                        JOptionPane.showMessageDialog(this,
                                "Light Mode Enabled!");
                    }

                    case "Logout" -> {
                        dispose();
                        new Login();
                    }
                }
            });

            sidebar.add(btn);
        }

        main.add(heading, BorderLayout.NORTH);
        main.add(stats, BorderLayout.CENTER);
        main.add(clock, BorderLayout.SOUTH);

        add(sidebar, BorderLayout.WEST);
        add(main, BorderLayout.CENTER);

        setVisible(true);
    }

    JPanel createCard(String title, String value) {

        JPanel p = new JPanel();
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        p.setLayout(new GridLayout(2, 1));

        JLabel t = new JLabel(title, JLabel.CENTER);
        JLabel v = new JLabel(value, JLabel.CENTER);

        t.setFont(new Font("Arial", Font.BOLD, 18));
        v.setFont(new Font("Arial", Font.PLAIN, 22));

        p.add(t);
        p.add(v);

        return p;
    }
}

// ---------------- MANAGE BOOKS ----------------
class ManageBooks extends JFrame {

    JTextField id, name, author, search;
    JComboBox<String> category;

    DefaultTableModel model;
    JTable table;

    File file = new File("books.txt");

    public ManageBooks() {

        setTitle("Manage Books");
        setSize(850, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel top = new JPanel();
        top.setBackground(new Color(220,235,250));

        id = new JTextField(5);
        name = new JTextField(8);
        author = new JTextField(8);
        search = new JTextField(10);

        String[] categories = {
                "Science",
                "Math",
                "Computer",
                "History",
                "English"
        };

        category = new JComboBox<>(categories);

        ImageIcon addIcon = new ImageIcon("add.png");
        ImageIcon deleteIcon = new ImageIcon("delete.png");
        ImageIcon searchIcon = new ImageIcon("search.png");

        JButton add = new JButton("Add", addIcon);
        JButton edit = new JButton("Edit");
        JButton update = new JButton("Update");
        JButton delete = new JButton("Delete", deleteIcon);
        JButton clear = new JButton("Clear");
        JButton save = new JButton("Save File");
        JButton find = new JButton("Search", searchIcon);

        top.add(new JLabel("ID"));
        top.add(id);

        top.add(new JLabel("Name"));
        top.add(name);

        top.add(new JLabel("Author"));
        top.add(author);

        top.add(new JLabel("Category"));
        top.add(category);

        top.add(add);
        top.add(edit);
        top.add(update);
        top.add(delete);
        top.add(clear);
        top.add(save);

        top.add(search);
        top.add(find);

        model = new DefaultTableModel(
                new String[]{"ID", "Name", "Author", "Category"}, 0);

        table = new JTable(model);
        table.setBackground(new Color(250,250,255));
        table.setRowHeight(25);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.getTableHeader().setBackground(new Color(74,144,226));
        table.getTableHeader().setForeground(Color.WHITE);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        loadData();

        add.addActionListener(e -> {

            if (id.getText().isEmpty() || name.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fill all fields!");
                return;
            }

            model.addRow(new Object[]{
                    id.getText(),
                    name.getText(),
                    author.getText(),
                    category.getSelectedItem()
            });

            JOptionPane.showMessageDialog(this,
                    "Book Added Successfully!");

            clearFields();
        });

        edit.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row >= 0) {
                id.setText(model.getValueAt(row, 0).toString());
                name.setText(model.getValueAt(row, 1).toString());
                author.setText(model.getValueAt(row, 2).toString());
            }
        });

        update.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row < 0) {
                JOptionPane.showMessageDialog(this,
                        "Select row first!");
                return;
            }

            model.setValueAt(id.getText(), row, 0);
            model.setValueAt(name.getText(), row, 1);
            model.setValueAt(author.getText(), row, 2);
            model.setValueAt(category.getSelectedItem(), row, 3);

            JOptionPane.showMessageDialog(this,
                    "Updated Successfully!");

            clearFields();
        });

        delete.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row < 0) {
                JOptionPane.showMessageDialog(this,
                        "Select row first!");
                return;
            }

            model.removeRow(row);

            JOptionPane.showMessageDialog(this,
                    "Deleted Successfully!");
        });

        clear.addActionListener(e -> clearFields());

        save.addActionListener(e -> {
            saveData();
            JOptionPane.showMessageDialog(this,
                    "All Book Data Saved Permanently!");
        });

        find.addActionListener(e -> searchBook());

        setVisible(true);
    }

    void clearFields() {
        id.setText("");
        name.setText("");
        author.setText("");
    }

    void saveData() {

        try {

            BufferedWriter bw = new BufferedWriter(new FileWriter(file));

            for (int i = 0; i < model.getRowCount(); i++) {

                bw.write(model.getValueAt(i, 0) + "," +
                        model.getValueAt(i, 1) + "," +
                        model.getValueAt(i, 2) + "," +
                        model.getValueAt(i, 3));

                bw.newLine();
            }

            bw.close();

            JOptionPane.showMessageDialog(this,
                    "Data Saved Successfully!");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error Saving File!");
        }
    }

    void loadData() {

        try {

            if (!file.exists()) return;

            BufferedReader br = new BufferedReader(new FileReader(file));

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");
                model.addRow(data);
            }

            br.close();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error Loading File!");
        }
    }

    void searchBook() {

        String key = search.getText().toLowerCase();

        for (int i = 0; i < model.getRowCount(); i++) {

            String book = model.getValueAt(i, 1).toString().toLowerCase();

            if (book.contains(key)) {

                table.setRowSelectionInterval(i, i);

                String details =
        "Book Found!\n\n" +
        "ID: " + model.getValueAt(i,0) + "\n" +
        "Name: " + model.getValueAt(i,1) + "\n" +
        "Author: " + model.getValueAt(i,2) + "\n" +
        "Category: " + model.getValueAt(i,3);

                JOptionPane.showMessageDialog(this, details);

                return;
            }
        }

        JOptionPane.showMessageDialog(this,
                "No Match Book Found!");
    }
}

// ---------------- MANAGE STUDENTS ----------------
class ManageStudents extends JFrame {

    JTextField semester, issuedBook;

    JTextField id, name;
    JTable table;
    DefaultTableModel model;

    public ManageStudents() {

        setTitle("Manage Students");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel();

        id = new JTextField(10);
        name = new JTextField(10);
        semester = new JTextField(10);
        issuedBook = new JTextField(10);

        JButton add = new JButton("Add");
        JButton delete = new JButton("Delete");

        panel.add(new JLabel("ID"));
        panel.add(id);

        panel.add(new JLabel("Name"));
        panel.add(name);

        panel.add(new JLabel("Semester"));
        panel.add(semester);

        panel.add(new JLabel("Issued Book"));
        panel.add(issuedBook);

        panel.add(add);
        panel.add(delete);

        model = new DefaultTableModel(new String[]{"ID", "Name", "Semester", "Issued Book"}, 0);
        table = new JTable(model);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        add.addActionListener(e -> {

            model.addRow(new Object[]{
                    id.getText(),
                    name.getText(),
                    semester.getText(),
                    issuedBook.getText()
            });

            JOptionPane.showMessageDialog(this,
                    "Student Added!");
        });

        delete.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row >= 0)
                model.removeRow(row);
        });

        setVisible(true);
    }
}

// ---------------- SEARCH ----------------
class SearchBooks extends JFrame {

    public SearchBooks() {

        setTitle("Search Books");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());
        getContentPane().setBackground(new Color(240,248,255));

        JTextField search = new JTextField(15);
        JButton btn = new JButton("Search");

        add(new JLabel("Enter Book Name"));
        add(search);
        add(btn);

        btn.addActionListener(e ->
                JOptionPane.showMessageDialog(this,
                        "Searching for: " + search.getText()));

        setVisible(true);
    }
}

// ---------------- ISSUE RETURN ----------------
class IssueReturn extends JFrame {

    public IssueReturn() {

        setTitle("Issue Return");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(6, 2, 10, 10));

        JTextField student = new JTextField();
        JTextField book = new JTextField();

        JLabel issueDate = new JLabel(LocalDate.now().toString());
        JLabel returnDate = new JLabel(LocalDate.now().plusDays(7).toString());

        JButton issue = new JButton("Issue Book");
        JButton ret = new JButton("Return Book");

        add(new JLabel("Student Name"));
        add(student);

        add(new JLabel("Book Name"));
        add(book);

        add(new JLabel("Issue Date"));
        add(issueDate);

        add(new JLabel("Return Date"));
        add(returnDate);

        add(issue);
        add(ret);

        issue.addActionListener(e ->
                JOptionPane.showMessageDialog(this,
                        "Book Issued Successfully!"));

        ret.addActionListener(e ->
                JOptionPane.showMessageDialog(this,
                        "Book Returned Successfully!"));

        setVisible(true);
    }
}

// ---------------- FINE ----------------
class FineManagement extends JFrame {

    JTextField studentName, studentId, bookName;

    public FineManagement() {

        setTitle("Fine Management");
        setSize(350, 200);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());
        getContentPane().setBackground(new Color(240,248,255));

        JTextField days = new JTextField(10);
        studentName = new JTextField(10);
        studentId = new JTextField(10);
        bookName = new JTextField(10);
        JButton calc = new JButton("Calculate Fine");

        add(new JLabel("Student Name"));
        add(studentName);

        add(new JLabel("Student ID"));
        add(studentId);

        add(new JLabel("Book Name"));
        add(bookName);

        add(new JLabel("Late Days"));
        add(days);
        add(calc);

        calc.addActionListener(e -> {

            try {

                int d = Integer.parseInt(days.getText());
                int fine = d * 10;

               JOptionPane.showMessageDialog(this,
        "Student: " + studentName.getText() +
                "\nStudent ID: " + studentId.getText() +
                "\nBook: " + bookName.getText() +
                "\nLate Days: " + d +
                "\nTotal Fine = " + fine);

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Invalid Input!");
            }
        });

        setVisible(true);
    }
}

// ---------------- REPORTS ----------------
class Reports extends JFrame {

    public Reports() {

        setTitle("Reports");
        setSize(500, 300);
        setLocationRelativeTo(null);

        JTextArea area = new JTextArea();
        area.setFont(new Font("Arial", Font.BOLD, 16));
        area.setBackground(new Color(250,250,240));

        area.setText(
                "LIBRARY REPORT\n\n" +
                        "Total Books : 150\n" +
                        "Issued Books : 40\n" +
                        "Students : 80\n" +
                        "Fine Collected : 5000\n"
        );

        add(new JScrollPane(area));

        setVisible(true);
    }
}

// ---------------- SETTINGS ----------------
class Settings extends JFrame {

    public Settings() {

        setTitle("Settings");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());
        getContentPane().setBackground(new Color(240,248,255));

        ImageIcon settingIcon = new ImageIcon("settings.png");
        JButton backup = new JButton("Backup Data", settingIcon);

        backup.addActionListener(e ->
                JOptionPane.showMessageDialog(this,
                        "Backup Completed Successfully!"));

        add(backup);

        setVisible(true);
    }
}

// ---------------- ABOUT ----------------
class About extends JFrame {

    public About() {

        setTitle("About System");
        setSize(450, 300);
        setLocationRelativeTo(null);

        JTextArea area = new JTextArea();
        area.setFont(new Font("Arial", Font.BOLD, 16));
        area.setBackground(new Color(250,250,240));

        area.setText(
                "ADVANCED LIBRARY MANAGEMENT SYSTEM\n\n" +
                        "Features:\n" +
                        "- CRUD Operations\n" +
                        "- File Handling\n" +
                        "- GUI using Swing\n" +
                        "- Search Books\n" +
                        "- Fine Management\n" +
                        "- Dashboard Statistics\n" +
                        "- Dark Mode\n" +
                        "- Reports\n" +
                        "- OOP Principles\n\n" +
                        "Developed in Java"
        );

        add(area);

        setVisible(true);
    }
}