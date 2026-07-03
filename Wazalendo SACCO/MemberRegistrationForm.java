import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class MemberRegistrationForm extends JFrame {

    private static final Color NAVY = new Color(4, 45, 94);
    private static final Color DARK_NAVY = new Color(2, 31, 70);
    private static final Color BLUE = new Color(9, 104, 210);
    private static final Color GOLD = new Color(255, 190, 30);
    private static final Color GREEN = new Color(27, 160, 65);
    private static final Color RED = new Color(224, 35, 35);
    private static final Color LIGHT_BORDER = new Color(190, 202, 220);
    private static final Color PAGE_BACKGROUND = new Color(244, 247, 252);

    private JTextField memberIdField;
    private JTextField fullNameField;
    private JTextField ninField;
    private JTextField phoneField;
    private JTextField depositField;
    private JLabel dateLabel;
    private JLabel timeLabel;

    public MemberRegistrationForm() {
        setTitle("Wazalendo SACCO - Membership Registration");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1200, 760));
        setContentPane(createMainLayout());
        startClock();
        pack();
        setLocationRelativeTo(null);
    }

    private JPanel createMainLayout() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(PAGE_BACKGROUND);

        mainPanel.add(createHeader(), BorderLayout.NORTH);
        mainPanel.add(createSidebar(), BorderLayout.WEST);
        mainPanel.add(createContentArea(), BorderLayout.CENTER);
        mainPanel.add(createFooter(), BorderLayout.SOUTH);

        return mainPanel;
    }

    private JPanel createHeader() {
        GradientPanel header = new GradientPanel(NAVY, DARK_NAVY);
        header.setPreferredSize(new Dimension(1200, 150));
        header.setLayout(new BorderLayout());
        header.setBorder(new EmptyBorder(18, 30, 18, 30));

        JPanel titleArea = new JPanel(new FlowLayout(FlowLayout.LEFT, 30, 0));
        titleArea.setOpaque(false);
        titleArea.add(new LogoPanel());

        JPanel titleText = new JPanel();
        titleText.setOpaque(false);
        titleText.setLayout(new BoxLayout(titleText, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("WAZALENDO SACCO");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 46));

        JLabel subtitle = new JLabel("MEMBERSHIP REGISTRATION SYSTEM");
        subtitle.setForeground(GOLD);
        subtitle.setFont(new Font("Arial", Font.BOLD, 26));

        titleText.add(Box.createVerticalStrut(12));
        titleText.add(title);
        titleText.add(subtitle);
        titleArea.add(titleText);

        JPanel userPanel = new JPanel(new GridLayout(3, 1, 6, 8));
        userPanel.setOpaque(false);
        userPanel.setBorder(new EmptyBorder(14, 40, 14, 20));

        dateLabel = new JLabel();
        timeLabel = new JLabel();

        userPanel.add(headerInfo("User: Admin"));
        userPanel.add(dateLabel);
        userPanel.add(timeLabel);

        header.add(titleArea, BorderLayout.WEST);
        header.add(userPanel, BorderLayout.EAST);

        return header;
    }

    private JLabel headerInfo(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.PLAIN, 18));
        return label;
    }

    private JPanel createSidebar() {
        GradientPanel sidebar = new GradientPanel(DARK_NAVY, NAVY);
        sidebar.setPreferredSize(new Dimension(235, 0));
        sidebar.setLayout(new BorderLayout());
        sidebar.setBorder(new EmptyBorder(20, 16, 22, 16));

        JPanel navItems = new JPanel();
        navItems.setOpaque(false);
        navItems.setLayout(new BoxLayout(navItems, BoxLayout.Y_AXIS));

        navItems.add(navButton("Dashboard", true));
        navItems.add(navButton("Register Member", false));
        navItems.add(navButton("View Members", false));
        navItems.add(navButton("Search Member", false));
        navItems.add(navButton("Reports", false));
        navItems.add(navButton("Settings", false));
        navItems.add(navButton("About", false));
        navItems.add(navButton("Exit", false));

        JPanel sloganPanel = new JPanel();
        sloganPanel.setOpaque(false);
        sloganPanel.setLayout(new BoxLayout(sloganPanel, BoxLayout.Y_AXIS));
        sloganPanel.setBorder(new EmptyBorder(18, 4, 14, 4));

        JSeparator line = new JSeparator();
        line.setForeground(new Color(155, 181, 215));
        sloganPanel.add(line);
        sloganPanel.add(Box.createVerticalStrut(22));
        sloganPanel.add(sidebarSlogan("Together We Grow,"));
        sloganPanel.add(Box.createVerticalStrut(8));
        sloganPanel.add(sidebarSlogan("Together We Prosper"));

        sidebar.add(navItems, BorderLayout.NORTH);
        sidebar.add(sloganPanel, BorderLayout.SOUTH);

        return sidebar;
    }

    private JButton navButton(String text, boolean selected) {
        JButton button = new JButton(text);
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setForeground(Color.WHITE);
        button.setBackground(selected ? BLUE : new Color(0, 0, 0, 0));
        button.setOpaque(selected);
        button.setBorder(new EmptyBorder(8, 18, 8, 12));
        return button;
    }

    private JLabel sidebarSlogan(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.ITALIC, 17));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
    }

    private JPanel createContentArea() {
        JPanel content = new JPanel(new BorderLayout(0, 14));
        content.setBackground(PAGE_BACKGROUND);
        content.setBorder(new EmptyBorder(18, 16, 14, 16));

        content.add(createRegistrationCard(), BorderLayout.CENTER);
        content.add(createSystemInfoPanel(), BorderLayout.SOUTH);

        return content;
    }

    private JPanel createRegistrationCard() {
        RoundedPanel card = new RoundedPanel(Color.WHITE, LIGHT_BORDER, 8);
        card.setLayout(new BorderLayout(18, 12));
        card.setBorder(new EmptyBorder(20, 22, 18, 22));

        JLabel heading = new JLabel("Member Registration");
        heading.setForeground(new Color(12, 50, 112));
        heading.setFont(new Font("Arial", Font.BOLD, 27));
        heading.setBorder(new EmptyBorder(0, 10, 12, 0));
        card.add(heading, BorderLayout.NORTH);

        JPanel body = new JPanel(new GridLayout(1, 2, 34, 0));
        body.setOpaque(false);
        body.add(createFormPanel());
        body.add(createRightPanel());
        card.add(body, BorderLayout.CENTER);

        return card;
    }

    private JPanel createFormPanel() {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);

        JPanel fields = new JPanel(new GridBagLayout());
        fields.setOpaque(false);
        fields.setBorder(new EmptyBorder(0, 0, 18, 8));

        memberIdField = textField("Enter Member ID");
        fullNameField = textField("Enter Full Name");
        ninField = textField("Enter 14 Digit NIN");
        phoneField = textField("Enter 10 Digit Phone Number");
        depositField = textField("Enter Initial Deposit Amount");

        addFormRow(fields, 0, "Member ID:", memberIdField);
        addFormRow(fields, 1, "Full Name:", fullNameField);
        addFormRow(fields, 2, "National ID / NIN:", ninField);
        addFormRow(fields, 3, "Phone Number:", phoneField);
        addFormRow(fields, 4, "Initial Deposit (UGX):", depositField);

        JPanel buttons = new JPanel(new GridLayout(1, 3, 12, 0));
        buttons.setOpaque(false);
        buttons.setBorder(new EmptyBorder(6, 16, 0, 0));

        JButton registerButton = actionButton("Register", GREEN);
        JButton clearButton = actionButton("Clear", new Color(247, 174, 17));
        JButton exitButton = actionButton("Exit", RED);

        registerButton.addActionListener(e -> registerMember());
        clearButton.addActionListener(e -> clearFields());
        exitButton.addActionListener(e -> System.exit(0));

        buttons.add(registerButton);
        buttons.add(clearButton);
        buttons.add(exitButton);

        wrapper.add(fields, BorderLayout.CENTER);
        wrapper.add(buttons, BorderLayout.SOUTH);
        getRootPane().setDefaultButton(registerButton);

        return wrapper;
    }

    private JTextField textField(String placeholder) {
        JTextField field = new JTextField(placeholder, 22);
        field.setFont(new Font("Arial", Font.PLAIN, 15));
        field.setForeground(new Color(40, 44, 52));
        field.setPreferredSize(new Dimension(340, 38));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(196, 200, 208)),
                new EmptyBorder(4, 12, 4, 12)));
        field.putClientProperty("placeholder", placeholder);
        field.setForeground(new Color(150, 154, 166));
        field.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                if (field.getText().equals(placeholder)) {
                    field.setText("");
                    field.setForeground(new Color(40, 44, 52));
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                if (field.getText().trim().isEmpty()) {
                    field.setText(placeholder);
                    field.setForeground(new Color(150, 154, 166));
                }
            }
        });
        return field;
    }

    private void addFormRow(JPanel panel, int row, String labelText, JTextField field) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = row;
        gbc.insets = new Insets(8, 0, 8, 12);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.BOLD, 15));
        gbc.gridx = 0;
        panel.add(label, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(field, gbc);
    }

    private JButton actionButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(150, 58));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setOpaque(true);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    private JPanel createRightPanel() {
        JPanel right = new JPanel(new BorderLayout(0, 22));
        right.setOpaque(false);
        right.add(createGuidelinesPanel(), BorderLayout.NORTH);
        right.add(new FamilyIllustrationPanel(), BorderLayout.CENTER);
        return right;
    }

    private JPanel createGuidelinesPanel() {
        RoundedPanel panel = new RoundedPanel(new Color(247, 251, 255), new Color(150, 190, 235), 8);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(16, 18, 16, 18));

        JLabel title = new JLabel("Registration Guidelines");
        title.setForeground(new Color(12, 57, 136));
        title.setFont(new Font("Arial", Font.BOLD, 15));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(title);
        panel.add(Box.createVerticalStrut(10));

        panel.add(guideline("All fields are required"));
        panel.add(guideline("NIN must be exactly 14 characters"));
        panel.add(guideline("Phone number must be 10 digits"));
        panel.add(guideline("Initial deposit must be greater than 0"));

        return panel;
    }

    private JLabel guideline(String text) {
        JLabel label = new JLabel("- " + text);
        label.setFont(new Font("Arial", Font.PLAIN, 14));
        label.setForeground(new Color(35, 45, 65));
        label.setBorder(new EmptyBorder(3, 0, 3, 0));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JPanel createSystemInfoPanel() {
        RoundedPanel panel = new RoundedPanel(Color.WHITE, LIGHT_BORDER, 8);
        panel.setLayout(new BorderLayout(0, 10));
        panel.setBorder(new EmptyBorder(12, 14, 12, 14));

        JLabel title = new JLabel("System Information");
        title.setForeground(new Color(12, 50, 112));
        title.setFont(new Font("Arial", Font.BOLD, 15));
        panel.add(title, BorderLayout.NORTH);

        JPanel cards = new JPanel(new GridLayout(1, 4, 16, 0));
        cards.setOpaque(false);
        cards.add(infoCard("Total Members", "128", "Registered Members", new Color(14, 84, 178)));
        cards.add(infoCard("Active Members", "115", "Active Accounts", GREEN));
        cards.add(infoCard("Total Deposits", "UGX 45,780,000", "All Members", new Color(238, 104, 12)));
        cards.add(infoCard("Today's Registrations", "5", "New Members", new Color(102, 55, 210)));

        panel.add(cards, BorderLayout.CENTER);
        return panel;
    }

    private JPanel infoCard(String label, String value, String detail, Color accent) {
        RoundedPanel card = new RoundedPanel(new Color(250, 252, 255), new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), 80), 8);
        card.setLayout(new BorderLayout(12, 0));
        card.setBorder(new EmptyBorder(12, 16, 12, 16));

        IconCircle icon = new IconCircle(accent);
        card.add(icon, BorderLayout.WEST);

        JPanel text = new JPanel();
        text.setOpaque(false);
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));

        JLabel labelView = new JLabel(label);
        labelView.setFont(new Font("Arial", Font.PLAIN, 13));

        JLabel valueView = new JLabel(value);
        valueView.setForeground(accent);
        valueView.setFont(new Font("Arial", Font.BOLD, 18));

        JLabel detailView = new JLabel(detail);
        detailView.setFont(new Font("Arial", Font.PLAIN, 13));

        text.add(labelView);
        text.add(Box.createVerticalStrut(5));
        text.add(valueView);
        text.add(Box.createVerticalStrut(5));
        text.add(detailView);

        card.add(text, BorderLayout.CENTER);
        return card;
    }

    private JPanel createFooter() {
        GradientPanel footer = new GradientPanel(NAVY, DARK_NAVY);
        footer.setPreferredSize(new Dimension(1200, 40));
        footer.setLayout(new BorderLayout());
        footer.setBorder(new EmptyBorder(0, 28, 0, 28));

        JLabel copyright = new JLabel("© 2025 Wazalendo SACCO. All Rights Reserved.", SwingConstants.CENTER);
        copyright.setForeground(Color.WHITE);
        copyright.setFont(new Font("Arial", Font.PLAIN, 13));

        JLabel version = new JLabel("Version 1.0.0");
        version.setForeground(Color.WHITE);
        version.setFont(new Font("Arial", Font.PLAIN, 13));

        footer.add(copyright, BorderLayout.CENTER);
        footer.add(version, BorderLayout.EAST);
        return footer;
    }

    private void startClock() {
        updateClockLabels();
        new javax.swing.Timer(1000, e -> updateClockLabels()).start();
    }

    private void updateClockLabels() {
        LocalDateTime now = LocalDateTime.now();
        dateLabel.setText("Date: " + now.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        timeLabel.setText("Time: " + now.format(DateTimeFormatter.ofPattern("hh:mm:ss a")));
        dateLabel.setForeground(Color.WHITE);
        timeLabel.setForeground(Color.WHITE);
        dateLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        timeLabel.setFont(new Font("Arial", Font.PLAIN, 18));
    }

    private String fieldValue(JTextField field) {
        String placeholder = (String) field.getClientProperty("placeholder");
        String value = field.getText().trim();
        return value.equals(placeholder) ? "" : value;
    }

    private void registerMember() {
        String memberId = fieldValue(memberIdField);
        String fullName = fieldValue(fullNameField);
        String nin = fieldValue(ninField);
        String phone = fieldValue(phoneField);
        String depositText = fieldValue(depositField);

        Double deposit = validateInput(memberId, fullName, nin, phone, depositText);

        if (deposit == null) {
            return;
        }

        try (Connection conn = DatabaseConnection.getConnection()) {
            DatabaseConnection.createMembersTableIfMissing(conn);

            String sql = "INSERT INTO Members " +
                    "(MemberID, FullName, NIN, PhoneNumber, InitialDeposit) " +
                    "VALUES (?, ?, ?, ?, ?)";

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, memberId);
                ps.setString(2, fullName);
                ps.setString(3, nin);
                ps.setString(4, phone);
                ps.setDouble(5, deposit);
                ps.executeUpdate();
            }

            JOptionPane.showMessageDialog(this, "Member registered successfully.");
            clearFields();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
        }
    }

    private Double validateInput(String memberId, String fullName, String nin,
            String phone, String depositText) {
        if (memberId.isEmpty() || fullName.isEmpty() || nin.isEmpty()
                || phone.isEmpty() || depositText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No field should be empty.");
            return null;
        }

        if (nin.length() != 14) {
            JOptionPane.showMessageDialog(this, "NIN must be exactly 14 characters.");
            return null;
        }

        if (!phone.matches("\\d{10}")) {
            JOptionPane.showMessageDialog(this, "Phone number must be numeric and 10 digits.");
            return null;
        }

        try {
            double deposit = Double.parseDouble(depositText);
            if (deposit <= 0) {
                JOptionPane.showMessageDialog(this, "Initial deposit must be positive.");
                return null;
            }
            return deposit;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Initial deposit must be a valid number.");
            return null;
        }
    }

    private void clearFields() {
        resetField(memberIdField);
        resetField(fullNameField);
        resetField(ninField);
        resetField(phoneField);
        resetField(depositField);
    }

    private void resetField(JTextField field) {
        String placeholder = (String) field.getClientProperty("placeholder");
        field.setText(placeholder);
        field.setForeground(new Color(150, 154, 166));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MemberRegistrationForm().setVisible(true));
    }

    private static class GradientPanel extends JPanel {
        private final Color start;
        private final Color end;

        GradientPanel(Color start, Color end) {
            this.start = start;
            this.end = end;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setPaint(new GradientPaint(0, 0, start, getWidth(), getHeight(), end));
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.dispose();
        }
    }

    private static class RoundedPanel extends JPanel {
        private final Color background;
        private final Color border;
        private final int radius;

        RoundedPanel(Color background, Color border, int radius) {
            this.background = background;
            this.border = border;
            this.radius = radius;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(background);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
            g2.setColor(border);
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
            g2.dispose();
        }
    }

    private static class LogoPanel extends JPanel {
        LogoPanel() {
            setOpaque(false);
            setPreferredSize(new Dimension(112, 112));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int size = Math.min(getWidth(), getHeight()) - 4;
            int x = (getWidth() - size) / 2;
            int y = (getHeight() - size) / 2;

            g2.setColor(Color.WHITE);
            g2.fillOval(x, y, size, size);
            g2.setColor(NAVY);
            g2.setStroke(new BasicStroke(3));
            g2.drawOval(x + 2, y + 2, size - 4, size - 4);
            g2.setColor(new Color(12, 80, 165));
            g2.fillArc(x + 18, y + 30, size - 36, size - 36, 180, 180);
            g2.setColor(new Color(245, 145, 35));
            g2.fillArc(x + 18, y + 30, size - 36, size - 36, 0, 180);
            g2.setColor(Color.WHITE);
            g2.setStroke(new BasicStroke(5));
            g2.drawLine(x + 35, y + 42, x + 74, y + 76);
            g2.drawLine(x + 74, y + 42, x + 35, y + 76);
            g2.setColor(DARK_NAVY);
            g2.setFont(new Font("Arial", Font.BOLD, 11));
            g2.drawString("WAZALENDO", x + 24, y + 25);
            g2.drawString("SACCO", x + 38, y + size - 12);
            g2.dispose();
        }
    }

    private static class FamilyIllustrationPanel extends JPanel {
        FamilyIllustrationPanel() {
            setOpaque(false);
            setPreferredSize(new Dimension(320, 220));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(13, 76, 166));
            g2.setStroke(new BasicStroke(6, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

            int w = getWidth();
            int h = getHeight();
            int roofY = 38;
            g2.drawLine(w / 2 - 120, roofY + 58, w / 2, roofY);
            g2.drawLine(w / 2, roofY, w / 2 + 120, roofY + 58);

            drawPerson(g2, w / 2 - 64, 110, 18, 58);
            drawPerson(g2, w / 2, 100, 22, 78);
            drawPerson(g2, w / 2 + 64, 100, 22, 78);
            drawPerson(g2, w / 2 + 110, 140, 12, 46);

            g2.draw(new Ellipse2D.Double(w / 2 - 64, 154, 50, 50));
            g2.drawLine(w / 2 - 130, 150, w / 2 - 120, 205);
            g2.drawLine(w / 2 - 120, 150, w / 2 - 105, 205);
            g2.drawLine(w / 2 - 134, 205, w / 2 - 98, 205);
            g2.drawLine(w / 2 - 105, 205, w / 2 + 92, 205);

            g2.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 17));
            g2.drawString("Your Future, Our Commitment", w / 2 - 142, h - 18);
            g2.dispose();
        }

        private void drawPerson(Graphics2D g2, int x, int y, int head, int body) {
            g2.fillOval(x - head / 2, y - head, head, head);
            g2.setStroke(new BasicStroke(8, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.drawLine(x, y + 4, x, y + body);
            g2.drawLine(x, y + 22, x - 18, y + 42);
            g2.drawLine(x, y + 22, x + 18, y + 42);
            g2.drawLine(x, y + body, x - 14, y + body + 38);
            g2.drawLine(x, y + body, x + 14, y + body + 38);
        }
    }

    private static class IconCircle extends JComponent {
        private final Color color;

        IconCircle(Color color) {
            this.color = color;
            setPreferredSize(new Dimension(52, 52));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 28));
            g2.fillOval(2, 2, 46, 46);
            g2.setColor(color);
            g2.setStroke(new BasicStroke(4));
            g2.drawOval(4, 4, 42, 42);

            Path2D check = new Path2D.Double();
            check.moveTo(16, 27);
            check.lineTo(23, 34);
            check.lineTo(36, 18);
            g2.draw(check);
            g2.dispose();
        }
    }
}
