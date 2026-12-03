import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ParcelUI extends JFrame {

    private final ParcelService service = new ParcelService();

    private JTextField trackingField;
    private JTextField senderField;
    private JTextField receiverField;
    private JTextField sourceField;
    private JTextField destinationField;
    private JTextField locationField;
    private JComboBox<String> typeCombo;
    private JComboBox<String> statusCombo;
    private JTable table;
    private DefaultTableModel model;

    public ParcelUI() {
        setTitle("Parcel Tracking System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1050, 700);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Add Parcel", createAddPanel());
        tabs.addTab("Track Parcel", createTrackPanel());
        tabs.addTab("Update Status", createUpdatePanel());
        tabs.addTab("All Parcels", createTablePanel());

        add(tabs);
        loadTable();
    }

    private JPanel createAddPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBorder(new EmptyBorder(25, 35, 25, 35));

        JLabel title = new JLabel("Add New Parcel", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        panel.add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(6, 2, 12, 12));

        trackingField = new JTextField();
        senderField = new JTextField();
        receiverField = new JTextField();
        sourceField = new JTextField();
        destinationField = new JTextField();
        typeCombo = new JComboBox<>(new String[]{"Document", "Package", "Fragile", "Electronics"});

        form.add(new JLabel("Tracking ID:"));
        form.add(trackingField);
        form.add(new JLabel("Sender Name:"));
        form.add(senderField);
        form.add(new JLabel("Receiver Name:"));
        form.add(receiverField);
        form.add(new JLabel("Source:"));
        form.add(sourceField);
        form.add(new JLabel("Destination:"));
        form.add(destinationField);
        form.add(new JLabel("Parcel Type:"));
        form.add(typeCombo);

        panel.add(form, BorderLayout.CENTER);

        JButton addButton = new JButton("Add Parcel");
        addButton.setFont(new Font("Arial", Font.BOLD, 16));
        addButton.addActionListener(e -> addParcel());

        JPanel bottom = new JPanel();
        bottom.add(addButton);
        panel.add(bottom, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createTrackPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBorder(new EmptyBorder(25, 35, 25, 35));

        JLabel title = new JLabel("Track Your Parcel", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        panel.add(title, BorderLayout.NORTH);

        JPanel search = new JPanel(new FlowLayout());
        trackingField = new JTextField(18);
        JButton trackButton = new JButton("Track Parcel");
        search.add(new JLabel("Tracking ID:"));
        search.add(trackingField);
        search.add(trackButton);

        JTextArea result = new JTextArea();
        result.setEditable(false);
        result.setFont(new Font("Monospaced", Font.PLAIN, 16));
        result.setBorder(new EmptyBorder(20, 20, 20, 20));

        trackButton.addActionListener(e -> {
            String id = trackingField.getText().trim();
            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter a tracking ID.");
                return;
            }

            Parcel p = service.findParcel(id);
            if (p == null) {
                result.setText("Parcel not found.");
            } else {
                result.setText(
                        "========== PARCEL DETAILS ==========\n\n" +
                        "Tracking ID    : " + p.getTrackingId() + "\n" +
                        "Sender         : " + p.getSender() + "\n" +
                        "Receiver       : " + p.getReceiver() + "\n" +
                        "Source         : " + p.getSource() + "\n" +
                        "Destination    : " + p.getDestination() + "\n" +
                        "Parcel Type    : " + p.getParcelType() + "\n" +
                        "Status         : " + p.getStatus() + "\n" +
                        "Current Place  : " + p.getCurrentLocation() + "\n"
                );
            }
        });

        panel.add(search, BorderLayout.NORTH);
        panel.add(new JScrollPane(result), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createUpdatePanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBorder(new EmptyBorder(25, 35, 25, 35));

        JLabel title = new JLabel("Update Parcel Status", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        panel.add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(3, 2, 12, 12));

        JTextField idField = new JTextField();
        locationField = new JTextField();
        statusCombo = new JComboBox<>(new String[]{
                "Booked", "In Transit", "Out for Delivery", "Delivered"
        });

        form.add(new JLabel("Tracking ID:"));
        form.add(idField);
        form.add(new JLabel("New Status:"));
        form.add(statusCombo);
        form.add(new JLabel("Current Location:"));
        form.add(locationField);

        panel.add(form, BorderLayout.CENTER);

        JButton updateButton = new JButton("Update Status");
        updateButton.setFont(new Font("Arial", Font.BOLD, 16));

        updateButton.addActionListener(e -> {
            String id = idField.getText().trim();
            String location = locationField.getText().trim();
            String status = (String) statusCombo.getSelectedItem();

            if (id.isEmpty() || location.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter Tracking ID and Current Location.");
                return;
            }

            if (service.updateStatus(id, status, location)) {
                JOptionPane.showMessageDialog(this, "Parcel status updated successfully.");
                loadTable();
            } else {
                JOptionPane.showMessageDialog(this, "Parcel not found or database error.");
            }
        });

        JPanel bottom = new JPanel();
        bottom.add(updateButton);
        panel.add(bottom, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("All Parcels", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        model = new DefaultTableModel(
                new String[]{"Tracking ID", "Sender", "Receiver", "Source", "Destination", "Status", "Location"},
                0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(25);

        JButton refresh = new JButton("Refresh");
        refresh.addActionListener(e -> loadTable());

        panel.add(title, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(refresh, BorderLayout.SOUTH);

        return panel;
    }

    private void addParcel() {
        String tracking = trackingField.getText().trim();
        String sender = senderField.getText().trim();
        String receiver = receiverField.getText().trim();
        String source = sourceField.getText().trim();
        String destination = destinationField.getText().trim();
        String type = (String) typeCombo.getSelectedItem();

        if (tracking.isEmpty() || sender.isEmpty() || receiver.isEmpty()
                || source.isEmpty() || destination.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        if (service.addParcel(tracking, sender, receiver, source, destination, type)) {
            JOptionPane.showMessageDialog(this,
                    "Parcel added successfully!\nTracking ID: " + tracking);

            trackingField.setText("");
            senderField.setText("");
            receiverField.setText("");
            sourceField.setText("");
            destinationField.setText("");
            loadTable();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Could not add parcel.\nCheck the Tracking ID and MySQL connection.");
        }
    }

    private void loadTable() {
        if (model == null) return;

        model.setRowCount(0);
        List<Parcel> parcels = service.getAllParcels();

        for (Parcel p : parcels) {
            model.addRow(new Object[]{
                    p.getTrackingId(),
                    p.getSender(),
                    p.getReceiver(),
                    p.getSource(),
                    p.getDestination(),
                    p.getStatus(),
                    p.getCurrentLocation()
            });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ParcelUI ui = new ParcelUI();
            ui.setVisible(true);
        });
    }
}
