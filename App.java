import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTabbedPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.BorderFactory;

/** Swing application controller and entry point for AutoCare Tracker. */
public class App {
    static Store store;
    static AutoCareController controller;
    static Models.User currentUser;
    static JFrame frame;
    static final Color TEAL = new Color(15, 118, 110);

    public static void main(String[] args) {
        launch();
    }

    static void launch() {
        SwingUtilities.invokeLater(() -> {
            try {
                store = Store.load();
                if (store.byEmail("admin@autocare.local") == null) {
                    String salt = Auth.token();
                    String secret = Auth.token();
                    Models.User admin = new Models.User(store.newId(), "Administrator", "admin@autocare.local",
                            salt, Auth.hash(secret, salt), true);
                    store.users.add(admin);
                    store.save();
                }
                currentUser = store.users.stream().filter(u -> !u.admin()).findFirst()
                        .orElseGet(() -> store.byEmail("admin@autocare.local"));
                controller = new AutoCareController(store);
                showHome();
            } catch (Exception ex) {
                ex.printStackTrace();
                Pages.notice(null, "Could not open AutoCare Tracker: " + ex.getMessage());
            }
        });
    }

    static void showHome() {
        if (frame != null) frame.dispose();
        frame = new JFrame("AutoCare Tracker — " + currentUser.name());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1120, 760);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(TEAL);
        header.setBorder(BorderFactory.createEmptyBorder(12, 18, 12, 18));
        JLabel brand = new JLabel("AUTOCARE  /  Mobility care, made simple");
        brand.setForeground(Color.WHITE);
        brand.setFont(new Font("SansSerif", Font.BOLD, 18));
        header.add(brand, BorderLayout.WEST);
        frame.add(header, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Home", Pages.home(store, currentUser, tabs));
        tabs.addTab("Overview", Pages.dashboard(store, currentUser));
        tabs.addTab("Search & Sort", Pages.search(controller, currentUser));
        tabs.addTab("Vehicles", Pages.records(store, currentUser, "vehicle"));
        tabs.addTab("Servicing", Pages.records(store, currentUser, "service"));
        tabs.addTab("Parts", Pages.records(store, currentUser, "part"));
        tabs.addTab("Fuel", Pages.records(store, currentUser, "fuel"));
        tabs.addTab("Feedback", Pages.feedback(store, currentUser));
        tabs.addTab("About", Pages.info("About Us",
                "AutoCare Tracker helps drivers keep servicing, parts and fuel costs in one place, so the next service is never a surprise."));
        tabs.addTab("Customer Care", Pages.info("Customer Care",
                "Having difficulty or need help? Contact support@example.com or call +977-0000000000."));
        tabs.addTab("Admin Dashboard", Pages.admin(store, controller));
        frame.add(tabs, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    static void refresh() { showHome(); }

    static void error(Exception ex) {
        ex.printStackTrace();
        if (frame != null) Pages.notice(frame, ex.getMessage() == null ? "Something went wrong." : ex.getMessage());
    }
}
