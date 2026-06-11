/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author T L S
 */
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.io.*;

// Custom Exception for Phone Validation
class InvalidPhoneException extends Exception {
    public InvalidPhoneException(String message) { super(message); }
}

public class Salonmanagementsystem extends JFrame {
    CardLayout cl;
    JPanel main;
    ArrayList<String> bookings = new ArrayList<>();
    
    JTextField nameF, phoneF, emailF;
    JCheckBox hair, facial, makeup, spa, manicure, hydra, cleanup, bleach;
    JTextArea billArea, adminArea, summaryArea;
    
    double totalBill = 0;
    Color pinkTheme = new Color(255, 192, 203); // Soft Pink

    public Salonmanagementsystem() {
        setTitle("💖 PINK PRO PARLOUR - ADMIN CRUD SYSTEM");
        setSize(850, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cl = new CardLayout();
        main = new JPanel(cl);

        // --- 1. HOME PANEL ---
        JPanel home = createPanel(new FlowLayout(FlowLayout.CENTER, 50, 250));
        JButton adminBtn = createPinkBtn("Admin Portal");
        JButton custBtn = createPinkBtn("Customer Portal");
        home.add(adminBtn); home.add(custBtn);

        // --- 2. REGISTER PANEL ---
        JPanel reg = createPanel(new GridLayout(5, 2, 15, 15));
        reg.setBorder(BorderFactory.createEmptyBorder(100, 100, 100, 100));
        nameF = new JTextField(); phoneF = new JTextField(); emailF = new JTextField();
        reg.add(new JLabel("Name:")); reg.add(nameF);
        reg.add(new JLabel("Phone:")); reg.add(phoneF);
        reg.add(new JLabel("Email:")); reg.add(emailF);
        JButton next = createPinkBtn("Next");
        JButton back1 = createPinkBtn("Back");
        reg.add(next); reg.add(back1);

        // --- 3. SERVICES PANEL ---
        JPanel service = createPanel(new GridLayout(10, 1, 5, 5));
        service.setBorder(BorderFactory.createTitledBorder("Select Services (10% Off on 3000+)"));
        hair = new JCheckBox("Hair Cut - 500"); facial = new JCheckBox("Facial - 1500");
        makeup = new JCheckBox("Makeup - 3000"); spa = new JCheckBox("Spa - 2000");
        manicure = new JCheckBox("Manicure - 800"); hydra = new JCheckBox("Hydra Facial - 4000");
        cleanup = new JCheckBox("Cleanup - 1200"); bleach = new JCheckBox("Bleaching - 1800");
        JButton billBtn = createPinkBtn("Generate Bill");
        JButton back2 = createPinkBtn("Back");
        service.add(hair); service.add(facial); service.add(makeup); service.add(spa);
        service.add(manicure); service.add(hydra); service.add(cleanup); service.add(bleach);
        service.add(billBtn); service.add(back2);

        // --- 4. BILL PANEL ---
        JPanel bill = createPanel(new BorderLayout());
        billArea = new JTextArea(); billArea.setBackground(new Color(255, 240, 245));
        JButton confirm = createPinkBtn("Confirm Booking");
        JButton back3 = createPinkBtn("Back");
        JPanel bBtns = createPanel(new FlowLayout()); bBtns.add(confirm); bBtns.add(back3);
        bill.add(new JScrollPane(billArea), BorderLayout.CENTER); bill.add(bBtns, BorderLayout.SOUTH);

        // --- 5. ADMIN CRUD PANEL ---
        JPanel admin = createPanel(new BorderLayout());
        adminArea = new JTextArea(); adminArea.setEditable(false);
        adminArea.setBackground(new Color(255, 245, 250));
        
        JButton refresh = createPinkBtn("Refresh");
        JButton update = createPinkBtn("Update Record");
        JButton delOne = createPinkBtn("Delete Selection");
        JButton delAll = createPinkBtn("Clear All");
        JButton logout = createPinkBtn("Logout");
        
        JPanel aBtns = createPanel(new FlowLayout());
        aBtns.add(refresh); aBtns.add(update); aBtns.add(delOne); aBtns.add(delAll); aBtns.add(logout);
        admin.add(aBtns, BorderLayout.NORTH);
        admin.add(new JScrollPane(adminArea), BorderLayout.CENTER);

        // --- 6. SUMMARY PANEL ---
        JPanel summary = createPanel(new BorderLayout());
        summaryArea = new JTextArea(); summaryArea.setBackground(new Color(245, 255, 245));
        JButton back5 = createPinkBtn("Back to Home");
        summary.add(new JScrollPane(summaryArea), BorderLayout.CENTER); summary.add(back5, BorderLayout.SOUTH);

        main.add(home, "home"); main.add(reg, "reg"); main.add(service, "service");
        main.add(bill, "bill"); main.add(admin, "admin"); main.add(summary, "summary");
        add(main);

        // ================= LOGIC & ACTIONS =================

        custBtn.addActionListener(e -> cl.show(main, "reg"));
        back1.addActionListener(e -> cl.show(main, "home"));
        back2.addActionListener(e -> cl.show(main, "reg"));
        back3.addActionListener(e -> cl.show(main, "service"));
        logout.addActionListener(e -> cl.show(main, "home"));
        back5.addActionListener(e -> cl.show(main, "home"));

        adminBtn.addActionListener(e -> {
            String pass = JOptionPane.showInputDialog(this, "Admin Password (Try 'admin123'):");
            if ("admin123".equals(pass)) { loadFromFile(); displayAdminData(); cl.show(main, "admin"); }
            else { JOptionPane.showMessageDialog(this, "Access Denied!"); }
        });

        next.addActionListener(e -> {
            try {
                if (!emailF.getText().contains("@")) throw new IllegalArgumentException("Email missing '@'");
                if (phoneF.getText().length() < 10) throw new InvalidPhoneException("Phone number too short!");
                cl.show(main, "service");
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Input Error: " + ex.getMessage()); }
        });

        billBtn.addActionListener(e -> {
            totalBill = 0;
            StringBuilder sb = new StringBuilder("--- PINK PARLOUR INVOICE ---\n\n");
            if(hair.isSelected()) totalBill+=500; if(facial.isSelected()) totalBill+=1500;
            if(makeup.isSelected()) totalBill+=3000; if(spa.isSelected()) totalBill+=2000;
            if(manicure.isSelected()) totalBill+=800; if(hydra.isSelected()) totalBill+=4000;
            
            if (totalBill > 3000) { totalBill *= 0.9; sb.append("(10% Loyalty Discount Applied)\n"); }
            sb.append("Total: Rs. ").append(totalBill);
            billArea.setText(sb.toString()); cl.show(main, "bill");
        });

        confirm.addActionListener(e -> {
            String record = nameF.getText() + " | " + phoneF.getText() + " | Rs." + totalBill;
            saveToFile(record);
            summaryArea.setText("✅ BOOKING SUCCESS!\n\n" + record);
            cl.show(main, "summary");
        });

        // --- ADMIN CRUD ACTIONS ---
        refresh.addActionListener(e -> { loadFromFile(); displayAdminData(); });
        
        delOne.addActionListener(e -> {
            try {
                int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Index to Delete:"));
                bookings.remove(id); saveAllToFile(); displayAdminData();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: Invalid Index!"); }
        });

        update.addActionListener(e -> {
            try {
                int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Index to Update:"));
                String newData = JOptionPane.showInputDialog("Edit Record:", bookings.get(id));
                if(newData != null) { bookings.set(id, newData); saveAllToFile(); displayAdminData(); }
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Update Failed!"); }
        });

        delAll.addActionListener(e -> {
            int confirmDel = JOptionPane.showConfirmDialog(this, "Delete ALL records?");
            if(confirmDel == 0) { bookings.clear(); saveAllToFile(); displayAdminData(); }
        });
    }

    // --- HELPER METHODS FOR GUI ---
    private JPanel createPanel(LayoutManager lm) {
        JPanel p = new JPanel(lm); p.setBackground(pinkTheme); return p;
    }

    private JButton createPinkBtn(String text) {
        JButton b = new JButton(text); b.setBackground(Color.WHITE);
        b.setForeground(Color.MAGENTA); b.setFocusPainted(false); return b;
    }

    // --- FILE HANDLING ---
    private void saveToFile(String data) {
        try (PrintWriter pw = new PrintWriter(new FileWriter("bookings.txt", true))) {
            pw.println(data); bookings.add(data);
        } catch (IOException e) { }
    }

    private void saveAllToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("bookings.txt"))) {
            for (String s : bookings) pw.println(s);
        } catch (IOException e) { }
    }

    private void loadFromFile() {
        bookings.clear();
        try (BufferedReader br = new BufferedReader(new FileReader("bookings.txt"))) {
            String line; while ((line = br.readLine()) != null) bookings.add(line);
        } catch (IOException e) { }
    }

    private void displayAdminData() {
        adminArea.setText("Index | Customer Details\n--------------------------\n");
        for (int i = 0; i < bookings.size(); i++) {
            adminArea.append("[" + i + "] " + bookings.get(i) + "\n");
        }
    }

    public static void main(String[] args) {
        new Salonmanagementsystem().setVisible(true);
    }
}
    

