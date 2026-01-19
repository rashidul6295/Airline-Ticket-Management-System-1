
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import Entity.Customer;
import java.awt.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Ticket extends JFrame implements ActionListener, MouseListener {
    // Components Declaration
    private JPanel panel;
    private JLabel label1, label2, label3, label4, label5, label6, label7, label8, label9, label10, label11, label12,
            label13;
    private JTextField fn, dt, FN, LN, p1, CN, D;
    private JComboBox combo, combo1, combo2;
    private JSpinner s1;
    private JButton bt, bt1, bt2, btDelete, btExit, btUpdate;
    private JTable jTable1;
    private JScrollPane scorllPane;
    private Color c1, c2, c3, c4;
    private Font f1, f2;
    private ImageIcon img;

    public Ticket() {
        // Frame setup
        super("Airline Ticket Management System");
        super.setBounds(100, 50, 1550, 850);
        super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panel setup
        panel = new JPanel();
        panel.setLayout(null);
        c1 = new Color(58, 247, 228);
        panel.setBackground(c1);

        // Fonts & Components
        f1 = new Font("Cambria", Font.BOLD, 32);
        f2 = new Font("Tahoma", Font.BOLD, 12);
        c2 = new Color(255, 0, 0);
        c3 = new Color(0, 247, 0);
        c4 = new Color(204, 204, 204);

        // Heading Name
        label1 = new JLabel("PRECISION AIRLINES");
        label1.setBounds(500, 0, 500, 100);
        label1.setForeground(c2);
        label1.setFont(f1);
        // label1.addMouseListener(this); // Registration
        panel.add(label1);

        // 1
        label2 = new JLabel("Customer Name");
        label2.setBounds(90, 110, 100, 20);
        label2.setFont(f2);
        panel.add(label2);

        fn = new JTextField();
        fn.setBounds(190, 110, 150, 20);
        panel.add(fn);

        // 2
        label3 = new JLabel("Departure Time");
        label3.setBounds(90, 140, 100, 20);
        label3.setFont(f2);
        panel.add(label3);

        dt = new JTextField();
        dt.setBounds(190, 140, 150, 20);
        panel.add(dt);

        // 3
        label4 = new JLabel("Flight ID");
        label4.setBounds(480, 110, 150, 20);
        label4.setFont(f2);
        panel.add(label4);

        FN = new JTextField();
        FN.setBounds(580, 110, 150, 20);
        panel.add(FN);

        // 4
        label5 = new JLabel("Arrival Time");
        label5.setBounds(480, 140, 150, 20);
        label5.setFont(f2);
        panel.add(label5);

        LN = new JTextField();
        LN.setBounds(580, 140, 150, 20);
        panel.add(LN);

        // 5
        label6 = new JLabel("Class");
        label6.setBounds(90, 170, 150, 20);
        label6.setFont(f2);
        panel.add(label6);

        String items[] = { "First Class", "Business class", "Economy class", "Premium Economy" };
        combo = new JComboBox(items);
        combo.setBounds(190, 170, 130, 20);
        combo.setBackground(c4);
        panel.add(combo);

        // 6
        label7 = new JLabel("Price");
        label7.setBounds(90, 200, 150, 20);
        label7.setFont(f2);
        panel.add(label7);

        p1 = new JTextField();
        p1.setBounds(190, 200, 150, 20);
        panel.add(p1);

        // 7
        label8 = new JLabel("Seats");
        label8.setBounds(90, 250, 150, 20);
        label8.setFont(f2);
        panel.add(label8);

        s1 = new JSpinner(new SpinnerNumberModel(0, 0, 100, 1));
        s1.setBounds(190, 250, 60, 20);
        panel.add(s1);

        // 8
        label10 = new JLabel("Date");
        label10.setBounds(480, 170, 150, 20);
        label10.setFont(f2);
        panel.add(label10);

        D = new JTextField();
        D.setBounds(580, 170, 150, 20);
        panel.add(D);

        // 9
        label12 = new JLabel("Source");
        label12.setBounds(880, 140, 150, 20);
        label12.setFont(f2);
        panel.add(label12);

        combo1 = new JComboBox(new String[] { "Bangladesh", "India", "Pakistan", "China", "Nepal" });
        combo1.setBounds(880, 170, 130, 20);
        combo1.setBackground(c4);
        panel.add(combo1);

        // 10
        label13 = new JLabel("Departure");
        label13.setBounds(1080, 140, 150, 20);
        label13.setFont(f2);
        panel.add(label13);

        combo2 = new JComboBox(new String[] { "India", "Bangladesh", "Pakistan", "China", "Nepal" });
        combo2.setBounds(1080, 170, 130, 20);
        combo2.setBackground(c4);
        panel.add(combo2);

        // 11 JTable initialization
        String[] columns = { "Flight ID", "Customer Name", "Date", "Departure Time", "Arrival Time", "Source",
                "Destination", "Class", "Seat", "Price" };
        jTable1 = new JTable(new DefaultTableModel(null, columns));
        jTable1.setEnabled(false);
        scorllPane = new JScrollPane(jTable1);
        scorllPane.setBounds(70, 450, 1400, 300);
        panel.add(scorllPane);

        // 12
        img = new ImageIcon("E:\\AIUB semister\\Java Project\\Picture\\LOGO.png");
        label4 = new JLabel(img);
        label4.setBounds(1000, 80, 500, 500); // (x, y, width, height)
        panel.add(label4);

        // 13
        bt = new JButton("Book Ticket");
        bt.setBounds(480, 350, 140, 50);
        bt.setBackground(c3);
        bt.setFont(f2);
        bt.addActionListener(this); // Registration
        bt.addMouseListener(this);
        panel.add(bt);

        // 14
        bt1 = new JButton("Clear");
        bt1.setBounds(640, 350, 140, 50);
        bt1.setBackground(Color.BLUE);
        bt1.setForeground(Color.BLACK);
        bt1.setFont(f2);
        bt1.addActionListener(this); // Registration
        panel.add(bt1);

        // 15 Exit Button
        btExit = new JButton("Exit");
        btExit.setBounds(320, 350, 140, 50);
        btExit.setBackground(Color.RED);
        btExit.setForeground(Color.BLACK);
        btExit.setFont(f2);
        btExit.addActionListener(this);
        panel.add(btExit);

        // 16
        label9 = new JLabel("Search by Name");
        label9.setBounds(480, 230, 200, 20);
        label9.setFont(f2);
        panel.add(label9);

        CN = new JTextField();
        CN.setBounds(580, 230, 150, 20);
        panel.add(CN);

        // 17
        bt2 = new JButton("Search");
        bt2.setBounds(629, 260, 100, 30);
        bt2.setBackground(Color.YELLOW);
        bt2.setFont(f2);
        bt2.addActionListener(this); // Registration
        bt2.addMouseListener(this);
        panel.add(bt2);

        // 18 Delete Button
        btDelete = new JButton("Cancel Ticket");
        btDelete.setBounds(800, 350, 140, 50);
        btDelete.setBackground(Color.RED);
        btDelete.setForeground(Color.BLACK);
        btDelete.setFont(f2);
        btDelete.addActionListener(this);
        panel.add(btDelete);

        // 19 Update Button
        btUpdate = new JButton("Update Info");
        btUpdate.setBounds(800, 290, 140, 50); // লোকেশন আপনার পছন্দমতো দিতে পারেন
        btUpdate.setBackground(Color.ORANGE);
        btUpdate.setFont(f2);
        btUpdate.addActionListener(this);
        panel.add(btUpdate);
        jTable1.addMouseListener(this);
        // 20
        super.add(panel);
    }

    // Action Event Handling
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == bt) {
            String fId = FN.getText();
            String cName = fn.getText();
            String dTime = dt.getText();
            String aTime = LN.getText();
            String pr = p1.getText();
            String dtStr = D.getText();
            String selClass = combo.getSelectedItem().toString();
            String src = combo1.getSelectedItem().toString();
            String dest = combo2.getSelectedItem().toString();
            String st = s1.getValue().toString();

            if (fId.isEmpty() || cName.isEmpty() || dtStr.isEmpty() || dTime.isEmpty() ||
                    aTime.isEmpty() || pr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!");
            } else if (st.equals("0")) {
                JOptionPane.showMessageDialog(this, "Please select at least 1 seat!");
            } else {
                Customer customer = new Customer(fId, cName, dtStr, dTime, aTime, src, dest, selClass, st, pr);
                customer.insertInfo();
                DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
                model.addRow(new Object[] { fId, cName, dtStr, dTime, aTime, src, dest, selClass, st, pr });

                JOptionPane.showMessageDialog(this, "Ticket Booked Successfully!");
                clearFields();
            }
            showInfo();
        }
        // 'clear' (bt1)
        else if (e.getSource() == bt1) {
            clearFields();
        }

        // Cancle Ticket Button
        else if (e.getSource() == btDelete) {
            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();

            // Check Selected Row
            int selectedRowIndex = jTable1.getSelectedRow();

            if (selectedRowIndex != -1) {
                // Remove Data form Table
                model.removeRow(selectedRowIndex);

                // update fiel
                updateFile();

                JOptionPane.showMessageDialog(this, "Deleted Successfully!");
                clearFields(); // Text field clear
            } else {
                JOptionPane.showMessageDialog(this, "Please select a row to delete.");
            }
        } else if (e.getSource() == btExit) {
            System.exit(0); // Close programe
        }

        // searce button
        else if (e.getSource() == bt2) {
            String searchName = CN.getText().trim();
            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            boolean found = false;

            if (searchName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a name to search!");
                return;
            }

            for (int i = 0; i < model.getRowCount(); i++) {
                if (model.getValueAt(i, 1).toString().equalsIgnoreCase(searchName)) {
                    jTable1.setRowSelectionInterval(i, i);
                    jTable1.setSelectionBackground(Color.YELLOW);
                    jTable1.scrollRectToVisible(jTable1.getCellRect(i, 0, true));
                    found = true;
                    break;
                }
            }
            if (!found)
                JOptionPane.showMessageDialog(this, "Customer Name not found!");
        }

        else if (e.getSource() == btUpdate) {
            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            int selectedRow = jTable1.getSelectedRow();

            if (selectedRow != -1) {
                // ১. টেবিলের ভ্যালু চেঞ্জ করা হচ্ছে
                model.setValueAt(FN.getText(), selectedRow, 0);
                model.setValueAt(fn.getText(), selectedRow, 1);
                model.setValueAt(D.getText(), selectedRow, 2);
                model.setValueAt(dt.getText(), selectedRow, 3);
                model.setValueAt(LN.getText(), selectedRow, 4);
                model.setValueAt(combo1.getSelectedItem().toString(), selectedRow, 5);
                model.setValueAt(combo2.getSelectedItem().toString(), selectedRow, 6);
                model.setValueAt(combo.getSelectedItem().toString(), selectedRow, 7);
                model.setValueAt(s1.getValue().toString(), selectedRow, 8);
                model.setValueAt(p1.getText(), selectedRow, 9);

                // ২. ফাইলে সেভ করা (তোমার আগের মেথড দিয়েই কাজ হবে)
                updateFile();

                JOptionPane.showMessageDialog(this, "Update Successful!");
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Please select a row to update.");
            }
        }

    }

    ////
    // Update file
    private void updateFile() {
        try {
            File file = new File("E:\\AIUB semister\\Java Project\\Data/ticketdata.txt");
            FileWriter fw = new FileWriter(file, false); // new input
            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();

            // Table for row Action
            for (int i = 0; i < model.getRowCount(); i++) {
                String rowString = "";
                for (int j = 0; j < model.getColumnCount(); j++) {
                    rowString += model.getValueAt(i, j).toString();
                    if (j < model.getColumnCount() - 1) {
                        rowString += ","; // use (,) for separation.
                    }
                }
                fw.write(rowString + "\n"); // Set line in file
            }
            fw.close();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error updating file!");
        }
    }

    // Text Field clear
    private void clearFields() {
        FN.setText(""); // Flight ID
        fn.setText(""); // Customer Name for input
        CN.setText(""); // Customer Name for search
        dt.setText(""); // Departure Time
        LN.setText(""); // Arrival Time
        D.setText(""); // Date
        p1.setText(""); // Price
        s1.setValue(0); // Seats spinner reset to 0

        // Reset ComboBOX
        combo.setSelectedIndex(0);
        combo1.setSelectedIndex(0);
        combo2.setSelectedIndex(0);
    }

    // Mouse Event Handling
    public void mouseClicked(MouseEvent me) {
        if (me.getSource() == label1) {
            label1.setForeground(Color.BLUE);
        } else if (me.getSource() == jTable1) {
            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            int selectedRow = jTable1.getSelectedRow();

            FN.setText(model.getValueAt(selectedRow, 0).toString()); // Flight ID
            fn.setText(model.getValueAt(selectedRow, 1).toString()); // Name
            D.setText(model.getValueAt(selectedRow, 2).toString()); // Date
            dt.setText(model.getValueAt(selectedRow, 3).toString()); // Dep Time
            LN.setText(model.getValueAt(selectedRow, 4).toString()); // Arr Time
            combo1.setSelectedItem(model.getValueAt(selectedRow, 5).toString()); // Source
            combo2.setSelectedItem(model.getValueAt(selectedRow, 6).toString()); // Dest
            combo.setSelectedItem(model.getValueAt(selectedRow, 7).toString()); // Class
            s1.setValue(Integer.parseInt(model.getValueAt(selectedRow, 8).toString())); // Seat
            p1.setText(model.getValueAt(selectedRow, 9).toString()); // Price
        }
    }

    public void mouseEntered(MouseEvent me) {
        if (me.getSource() == bt2) {
            bt2.setBackground(Color.GREEN);
            bt2.setForeground(Color.BLUE);
        }
    }

    public void mouseExited(MouseEvent me) {
        if (me.getSource() == bt2) {
            bt2.setBackground(Color.YELLOW);
            bt2.setForeground(Color.BLACK);
        }
    }

    public void mousePressed(MouseEvent me) {
    }

    public void mouseReleased(MouseEvent me) {
    }

    private void showInfo() {
        try {
            File file = new File("E:\\AIUB semister\\Java Project\\Data/ticketdata.txt");
            if (file.exists()) {
                FileReader fr = new FileReader(file);
                BufferedReader br = new BufferedReader(fr);
                DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
                model.setRowCount(0); // Clear Table

                String line;
                while ((line = br.readLine()) != null) {
                    // Skip null line
                    if (line.trim().isEmpty()) {
                        continue;
                    }

                    // use koma
                    String[] rowData = line.split(",");

                    // If all Information are correct than save it
                    if (rowData.length >= 10) {
                        model.addRow(rowData);
                    }
                }
                br.close();
                fr.close();
            }
        } catch (Exception ioe) {
            ioe.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error occurs while reading data");
        }
    }
}