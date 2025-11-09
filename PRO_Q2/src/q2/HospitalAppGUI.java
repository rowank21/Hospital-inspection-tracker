package q2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Swing GUI for capturing up to 5 hospital inspection records.
 * - Text fields for name and location
 * - Combo box for years since last inspection (1-5)
 * - Buttons: Save, Print (to list box), Clear
 * - Menu: File->Exit, Tools->Save/Print/Clear
 */
public class HospitalAppGUI extends JFrame {

    private JTextField txtName, txtLocation;
    private JComboBox<Integer> cmbYears;
    private DefaultListModel<String> listModel;
    private JList<String> listBox;
    private HospitalManager manager;

    public HospitalAppGUI() {
        super("Hospital Inspection Manager");
        manager = new HospitalManager();
        initComponents();
    }

    private void initComponents() {
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Input panel
        JLabel lblName = new JLabel("Hospital Name:");
        JLabel lblLocation = new JLabel("Location:");
        JLabel lblYears = new JLabel("Years since inspection:");

        txtName = new JTextField(20);
        txtLocation = new JTextField(20);

        Integer[] years = {1, 2, 3, 4, 5};
        cmbYears = new JComboBox<>(years);

        JPanel input = new JPanel(new GridLayout(3, 2, 5,5));
        input.add(lblName); input.add(txtName);
        input.add(lblLocation); input.add(txtLocation);
        input.add(lblYears); input.add(cmbYears);

        // Buttons
        JButton btnSave = new JButton("Save Inspection");
        JButton btnPrint = new JButton("Print Inspections");
        JButton btnClear = new JButton("Clear");

        btnSave.addActionListener(e -> saveAction());
        btnPrint.addActionListener(e -> printAction());
        btnClear.addActionListener(e -> clearAction());

        JPanel btnPanel = new JPanel();
        btnPanel.add(btnSave); btnPanel.add(btnPrint); btnPanel.add(btnClear);

        // List box for output
        listModel = new DefaultListModel<>();
        listBox = new JList<>(listModel);

        // Menu
        JMenuBar bar = new JMenuBar();
        JMenu file = new JMenu("File");
        JMenuItem exit = new JMenuItem("Exit");
        exit.addActionListener(e -> dispose());
        file.add(exit);

        JMenu tools = new JMenu("Tools");
        JMenuItem miSave = new JMenuItem("Save Inspections");
        JMenuItem miPrint = new JMenuItem("Print Inspections");
        JMenuItem miClear = new JMenuItem("Clear");

        miSave.addActionListener(e -> saveAction());
        miPrint.addActionListener(e -> printAction());
        miClear.addActionListener(e -> clearAction());

        tools.add(miSave); tools.add(miPrint); tools.add(miClear);

        bar.add(file); bar.add(tools);
        setJMenuBar(bar);

        // Layout
        add(input, BorderLayout.NORTH);
        add(new JScrollPane(listBox), BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);
    }

    // Save button / menu action
    private void saveAction() {
        String name = txtName.getText().trim();
        String location = txtLocation.getText().trim();
        int years = (Integer) cmbYears.getSelectedItem();

        HospitalData data = new HospitalData(name, location, years);
        if (!manager.validate(data)) {
            JOptionPane.showMessageDialog(this, "Invalid input. Name and location must not be empty. Years must be 1-5.");
            return;
        }

        if (!manager.saveInspection(data)) {
            JOptionPane.showMessageDialog(this, "Could not save. Max 5 records or invalid data.");
            return;
        }

        JOptionPane.showMessageDialog(this, "Inspection saved.");
        clearInputs();
    }

    // Print to the list box
    private void printAction() {
        listModel.clear();
        HospitalData[] list = manager.getInspections();
        if (list.length == 0) {
            listModel.addElement("No inspections saved.");
            return;
        }
        for (HospitalData d : list) {
            listModel.addElement(d.toString());
        }
    }

    // Clear inputs and list (menu Clear clears both)
    private void clearAction() {
        manager.clearAll();
        clearInputs();
        listModel.clear();
    }

    private void clearInputs() {
        txtName.setText("");
        txtLocation.setText("");
        cmbYears.setSelectedIndex(0);
    }

    // Save to file action (call this when you need to persist)
    private void saveToFileAction() {
        boolean ok = manager.saveToFile("inspections.txt");
        if (ok) {
            JOptionPane.showMessageDialog(this, "Inspections saved to inspections.txt");
        } else {
            JOptionPane.showMessageDialog(this, "Error saving file.");
        }
    }

    // Provide a file-save menu item if needed (not wired to a separate button to avoid confusion)
    // You can call saveToFileAction() from another menu item if you want separate save-to-file behavior.

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            HospitalAppGUI gui = new HospitalAppGUI();
            gui.setVisible(true);
        });
    }
}
