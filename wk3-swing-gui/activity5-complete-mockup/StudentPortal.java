import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class StudentPortal {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(StudentPortal::createAndShow);
    }

    private static void createAndShow() {
        // ============================================================
        // 1. THE MAIN WINDOW
        // ============================================================
        JFrame frame = new JFrame("University Student Portal");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 600);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        // ============================================================
        // 2. HEADER (NORTH) — BorderLayout inside
        // ============================================================
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(25, 55, 115)); // dark blue
        header.setBorder(new EmptyBorder(10, 15, 10, 15));

        JLabel title = new JLabel("University Student Portal");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        JButton logoutButton = new JButton("Logout");
        logoutButton.setBackground(new Color(200, 60, 60));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFocusPainted(false);

        header.add(title, BorderLayout.WEST);
        header.add(logoutButton, BorderLayout.EAST);
        frame.add(header, BorderLayout.NORTH);

        // ============================================================
        // 3. SIDEBAR (WEST) — GridLayout with 6 rows
        // ============================================================
        JPanel sidebar = new JPanel(new GridLayout(6, 1, 5, 5));
        sidebar.setPreferredSize(new Dimension(180, 0));
        sidebar.setBackground(new Color(240, 240, 245));
        sidebar.setBorder(new EmptyBorder(15, 10, 15, 10));

        String[] menuItems = {
            "Dashboard", "Courses", "Grades",
            "Fees", "Timetable", "Messages"
        };

        for (String item : menuItems) {
            JButton btn = new JButton(item);
            btn.setHorizontalAlignment(SwingConstants.LEFT);
            btn.setBackground(Color.WHITE);
            btn.setFocusPainted(false);
            sidebar.add(btn);
        }
        frame.add(sidebar, BorderLayout.WEST);

        // ============================================================
        // 4. MAIN CONTENT AREA (CENTER)
        // ============================================================
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new EmptyBorder(20, 20, 20, 20));
        content.setBackground(Color.WHITE);

        // Welcome message
        JLabel welcome = new JLabel("Welcome, John Doe!");
        welcome.setFont(new Font("Arial", Font.BOLD, 22));
        welcome.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.add(welcome);
        content.add(Box.createVerticalStrut(20));

        // ---- Stats Cards ----
        JPanel cardsPanel = new JPanel(new GridLayout(1, 3, 15, 15));
        cardsPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
        cardsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        cardsPanel.add(createStatCard("GPA", "3.75", new Color(100, 180, 100)));
        cardsPanel.add(createStatCard("Credits", "45 / 120", new Color(70, 130, 180)));
        cardsPanel.add(createStatCard("Fee Balance", "KES 12,500", new Color(220, 140, 50)));

        content.add(cardsPanel);
        content.add(Box.createVerticalStrut(20));

        // ---- Recent Announcements ----
        JLabel announcementsTitle = new JLabel("Recent Announcements");
        announcementsTitle.setFont(new Font("Arial", Font.BOLD, 16));
        announcementsTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.add(announcementsTitle);
        content.add(Box.createVerticalStrut(10));

        JTextArea announcements = new JTextArea(
            "• Midterm exam timetable is now available.\n" +
            "• Course registration deadline: Friday, 5:00 PM.\n" +
            "• Library extended hours begin next week."
        );
        announcements.setEditable(false);
        announcements.setFont(new Font("Arial", Font.PLAIN, 14));
        announcements.setBorder(new EmptyBorder(10, 10, 10, 10));
        JScrollPane scrollPane = new JScrollPane(announcements);
        scrollPane.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.add(scrollPane);

        frame.add(content, BorderLayout.CENTER);

        // ============================================================
        // 5. STATUS BAR (SOUTH)
        // ============================================================
        JLabel status = new JLabel("Connected | Thread: " + Thread.currentThread().getName());
        status.setBorder(new EmptyBorder(6, 15, 6, 15));
        frame.add(status, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    private static JPanel createStatCard(String heading, String value, Color accentColor) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(accentColor);
        card.setBorder(new EmptyBorder(12, 15, 12, 15));

        JLabel titleLbl = new JLabel(heading);
        titleLbl.setForeground(Color.WHITE);
        titleLbl.setFont(new Font("Arial", Font.BOLD, 14));

        JLabel valLbl = new JLabel(value);
        valLbl.setForeground(Color.WHITE);
        valLbl.setFont(new Font("Arial", Font.BOLD, 22));

        card.add(titleLbl, BorderLayout.NORTH);
        card.add(valLbl, BorderLayout.CENTER);
        return card;
    }
}