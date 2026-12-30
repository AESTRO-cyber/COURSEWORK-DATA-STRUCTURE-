import java.awt.*;
import java.time.LocalDate;
import java.util.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/** Swing panels for AutoCare Tracker. */
final class Pages {
    static final Color BG = new Color(241, 245, 249), TEAL = new Color(15, 118, 110);
    static final Color NAVY = new Color(20, 43, 68), MUTED = new Color(91, 108, 124), GOLD = new Color(232, 170, 55);

    /** Professional landing page assembled entirely from Swing components. */
    static JPanel home(Store s, Models.User u, JTabbedPane tabs) {
        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(BG);
        JPanel content = new JPanel();
        content.setBackground(BG);
        content.setBorder(BorderFactory.createEmptyBorder(24, 34, 0, 34));
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        JPanel hero = new JPanel(new GridLayout(1, 2, 26, 0));
        hero.setBackground(NAVY);
        hero.setBorder(BorderFactory.createEmptyBorder(30, 34, 30, 34));
        JPanel message = new JPanel();
        message.setOpaque(false);
        message.setLayout(new BoxLayout(message, BoxLayout.Y_AXIS));
        JLabel eyebrow = new JLabel("A BETTER WAY TO CARE FOR YOUR CAR");
        eyebrow.setForeground(new Color(129, 220, 204));
        eyebrow.setFont(new Font("SansSerif", Font.BOLD, 12));
        JLabel headline = new JLabel("Keep every journey ready for the road.");
        headline.setForeground(Color.WHITE);
        headline.setFont(new Font("SansSerif", Font.BOLD, 30));
        JLabel copy = new JLabel("Track maintenance, fuel and vehicle costs in one clear place.");
        copy.setForeground(new Color(220, 230, 239));
        message.add(eyebrow);
        message.add(Box.createVerticalStrut(12));
        message.add(headline);
        message.add(Box.createVerticalStrut(10));
        message.add(copy);
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        actions.setOpaque(false);
        JButton vehicles = button("Manage vehicles");
        vehicles.addActionListener(e -> selectTab(tabs, "Vehicles"));
        JButton service = new JButton("Plan a service");
        service.addActionListener(e -> selectTab(tabs, "Servicing"));
        actions.add(vehicles);
        actions.add(service);
        message.add(Box.createVerticalStrut(12));
        message.add(actions);
        JPanel snapshot = new JPanel();
        snapshot.setBackground(new Color(31, 61, 88));
        snapshot.setBorder(BorderFactory.createEmptyBorder(22, 22, 22, 22));
        snapshot.setLayout(new BoxLayout(snapshot, BoxLayout.Y_AXIS));
        JLabel snapTitle = new JLabel("YOUR GARAGE AT A GLANCE");
        snapTitle.setForeground(new Color(183, 205, 222));
        snapTitle.setFont(new Font("SansSerif", Font.BOLD, 12));
        JLabel count = new JLabel(String.valueOf(s.of(u.id(), "vehicle").size()));
        count.setForeground(Color.WHITE);
        count.setFont(new Font("SansSerif", Font.BOLD, 42));
        JLabel caption = new JLabel("vehicles in your care");
        caption.setForeground(Color.WHITE);
        long pending = s.of(u.id(), "service").stream().filter(e -> !e.done()).count();
        JLabel due = new JLabel(pending + " planned or pending services");
        due.setForeground(new Color(183, 205, 222));
        snapshot.add(snapTitle);
        snapshot.add(Box.createVerticalStrut(12));
        snapshot.add(count);
        snapshot.add(caption);
        snapshot.add(Box.createVerticalStrut(22));
        snapshot.add(due);
        hero.add(message);
        hero.add(snapshot);
        hero.setMaximumSize(new Dimension(Integer.MAX_VALUE, 250));
        content.add(hero);

        content.add(Box.createVerticalStrut(28));
        content.add(sectionTitle("Complete care, all in one place", "Simple tools to keep ownership organized."));
        JPanel services = new JPanel(new GridLayout(2, 3, 14, 14));
        services.setOpaque(false);
        services.add(
                serviceCard("01", "Vehicle records", "Keep plates and odometer readings together.", "Vehicles", tabs));
        services.add(serviceCard("02", "Service planning", "Schedule upcoming work and track completed care.",
                "Servicing", tabs));
        services.add(serviceCard("03", "Parts & expenses", "Record replacement parts and other costs.", "Parts", tabs));
        services.add(serviceCard("04", "Fuel tracking", "Log fill-ups and understand fuel efficiency.", "Fuel", tabs));
        services.add(
                serviceCard("05", "Clear overview", "See your vehicles and spending at a glance.", "Overview", tabs));
        services.add(serviceCard("06", "Your feedback", "Help us make AutoCare Tracker better.", "Feedback", tabs));
        content.add(services);
        content.add(Box.createVerticalStrut(30));

        content.add(sectionTitle("Trusted for everyday journeys",
                "A few words from drivers who keep their car care organized."));
        JPanel quotes = new JPanel(new GridLayout(1, 3, 14, 0));
        quotes.setOpaque(false);
        quotes.add(
                testimonial("“I no longer have to search through old receipts to remember when my car was serviced.”",
                        "Maya R.", "AutoCare member"));
        quotes.add(testimonial("“The fuel and maintenance records make it much easier to plan my monthly costs.”",
                "Daniel K.", "Everyday driver"));
        quotes.add(testimonial("“A clean, straightforward place for all the details I used to keep in separate notes.”",
                "Anita S.", "AutoCare member"));
        content.add(quotes);
        content.add(Box.createVerticalStrut(28));

        JPanel footer = new JPanel(new BorderLayout(12, 8));
        footer.setBackground(NAVY);
        footer.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));
        JLabel footBrand = new JLabel("AUTOCARE TRACKER");
        footBrand.setForeground(Color.WHITE);
        footBrand.setFont(new Font("SansSerif", Font.BOLD, 14));
        JLabel footText = new JLabel(
                "Thoughtful care for every mile.   •   Support: support@example.com   •   +977-0000000000");
        footText.setForeground(new Color(200, 215, 228));
        footer.add(footBrand, BorderLayout.WEST);
        footer.add(footText, BorderLayout.CENTER);
        content.add(footer);
        content.add(Box.createVerticalStrut(18));
        page.add(new JScrollPane(content), BorderLayout.CENTER);
        return page;
    }

    static void selectTab(JTabbedPane tabs, String title) {
        for (int i = 0; i < tabs.getTabCount(); i++)
            if (tabs.getTitleAt(i).equals(title)) {
                tabs.setSelectedIndex(i);
                return;
            }
    }

    static JPanel sectionTitle(String title, String subtitle) {
        JPanel p = new JPanel();
        p.setOpaque(false);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        JLabel h = new JLabel(title);
        h.setForeground(NAVY);
        h.setFont(new Font("SansSerif", Font.BOLD, 22));
        JLabel sub = new JLabel(subtitle);
        sub.setForeground(MUTED);
        p.add(h);
        p.add(Box.createVerticalStrut(4));
        p.add(sub);
        p.add(Box.createVerticalStrut(12));
        return p;
    }

    static JPanel serviceCard(String number, String title, String text, String destination, JTabbedPane tabs) {
        JPanel c = new JPanel();
        c.setBackground(Color.WHITE);
        c.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(220, 228, 236)),
                BorderFactory.createEmptyBorder(16, 16, 14, 16)));
        c.setLayout(new BoxLayout(c, BoxLayout.Y_AXIS));
        JLabel n = new JLabel(number);
        n.setForeground(TEAL);
        n.setFont(new Font("SansSerif", Font.BOLD, 12));
        JLabel h = new JLabel(title);
        h.setForeground(NAVY);
        h.setFont(new Font("SansSerif", Font.BOLD, 16));
        JTextArea d = new JTextArea(text);
        d.setEditable(false);
        d.setLineWrap(true);
        d.setWrapStyleWord(true);
        d.setOpaque(false);
        d.setForeground(MUTED);
        d.setFocusable(false);
        JButton open = new JButton("Explore  ›");
        open.setForeground(TEAL);
        open.setBorderPainted(false);
        open.setContentAreaFilled(false);
        open.setHorizontalAlignment(SwingConstants.LEFT);
        open.addActionListener(e -> selectTab(tabs, destination));
        c.add(n);
        c.add(Box.createVerticalStrut(8));
        c.add(h);
        c.add(Box.createVerticalStrut(7));
        c.add(d);
        c.add(Box.createVerticalGlue());
        c.add(open);
        return c;
    }

    static JPanel testimonial(String quote, String name, String detail) {
        JPanel c = new JPanel();
        c.setBackground(Color.WHITE);
        c.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(220, 228, 236)),
                BorderFactory.createEmptyBorder(18, 18, 18, 18)));
        c.setLayout(new BoxLayout(c, BoxLayout.Y_AXIS));
        JLabel stars = new JLabel("★★★★★");
        stars.setForeground(GOLD);
        stars.setFont(new Font("SansSerif", Font.BOLD, 16));
        JTextArea q = new JTextArea(quote);
        q.setEditable(false);
        q.setLineWrap(true);
        q.setWrapStyleWord(true);
        q.setOpaque(false);
        q.setForeground(NAVY);
        q.setFocusable(false);
        JLabel who = new JLabel(name);
        who.setForeground(NAVY);
        who.setFont(new Font("SansSerif", Font.BOLD, 13));
        JLabel role = new JLabel(detail);
        role.setForeground(MUTED);
        c.add(stars);
        c.add(Box.createVerticalStrut(12));
        c.add(q);
        c.add(Box.createVerticalGlue());
        c.add(Box.createVerticalStrut(16));
        c.add(who);
        c.add(role);
        return c;
    }

    static JPanel card(String title) {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(220, 228, 236)),
                BorderFactory.createEmptyBorder(18, 18, 18, 18)));
        JLabel h = new JLabel(title);
        h.setFont(new Font("SansSerif", Font.BOLD, 19));
        h.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(h);
        p.add(Box.createVerticalStrut(12));
        return p;
    }

    static JButton button(String text) {
        JButton b = new JButton(text);
        b.setBackground(TEAL);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        return b;
    }

    static void field(JPanel p, String label, JComponent input) {
        JLabel l = new JLabel(label);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        input.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        input.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(l);
        p.add(input);
        p.add(Box.createVerticalStrut(8));
    }

    static void notice(Component parent, String text) {
        JOptionPane.showMessageDialog(parent, text == null ? "Please check your input." : text, "AutoCare Tracker",
                JOptionPane.INFORMATION_MESSAGE);
    }

    static String money(double n) {
        return String.format("Rs %,.2f", n);
    }

    static JPanel base(String title) {
        JPanel p = new JPanel(new BorderLayout(12, 12));
        p.setBackground(BG);
        p.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        JLabel h = new JLabel(title);
        h.setFont(new Font("SansSerif", Font.BOLD, 23));
        p.add(h, BorderLayout.NORTH);
        return p;
    }

    static JPanel dashboard(Store s, Models.User u) {
        JPanel p = base("Overview");
        JPanel body = new JPanel();
        body.setOpaque(false);
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        JPanel stats = new JPanel(new GridLayout(1, 5, 10, 10));
        stats.setOpaque(false);
        String[] labels = { "Vehicles", "Servicing", "Parts", "Fuel", "Total spent" };
        double service = s.total(u.id(), "service"), parts = s.total(u.id(), "part"), fuel = s.total(u.id(), "fuel");
        String[] vals = { "" + s.of(u.id(), "vehicle").size(), money(service), money(parts), money(fuel),
                money(service + parts + fuel) };
        for (int i = 0; i < labels.length; i++) {
            JPanel c = card(labels[i]);
            JLabel v = new JLabel(vals[i]);
            v.setFont(new Font("SansSerif", Font.BOLD, 19));
            c.add(v);
            stats.add(c);
        }
        body.add(stats);
        body.add(Box.createVerticalStrut(18));
        body.add(new JLabel("Pending services"));
        java.util.List<Models.Entry> due = s.of(u.id(), "service").stream().filter(e -> !e.done()).toList();
        body.add(table(new String[] { "Date", "Vehicle", "Service", "Status", "Cost" }, due, false));
        body.add(Box.createVerticalStrut(14));
        body.add(new JLabel("Fuel efficiency (full tank entries)"));
        for (Models.Entry v : s.of(u.id(), "vehicle")) {
            java.util.List<Models.Entry> fills = s.of(u.id(), "fuel").stream()
                    .filter(f -> f.vehicle().equals(v.title())).sorted(Comparator.comparingInt(Models.Entry::odometer))
                    .toList();
            if (fills.size() > 1) {
                int km = fills.get(fills.size() - 1).odometer() - fills.get(0).odometer();
                double litres = fills.stream().skip(1).mapToDouble(Models.Entry::qty).sum();
                if (km > 0 && litres > 0)
                    body.add(new JLabel(v.title() + ": " + String.format("%.1f km/L", km / litres)));
            }
        }
        p.add(new JScrollPane(body), BorderLayout.CENTER);
        return p;
    }

    static JPanel records(Store s, Models.User u, String type) {
        String heading = Map.of("vehicle", "My vehicles", "service", "Servicing (past and future)", "part",
                "Parts changes and other expenses", "fuel", "Fuel expenses").get(type);
        JPanel p = base(heading);
        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        if (!type.equals("vehicle") && s.of(u.id(), "vehicle").isEmpty()) {
            content.add(new JLabel("First add a vehicle in the Vehicles tab."));
            p.add(content, BorderLayout.CENTER);
            return p;
        }
        JPanel form = card("Add new " + (type.equals("vehicle") ? "vehicle" : type));
        form.setLayout(new GridLayout(0, 2, 8, 4));
        JTextField title = new JTextField(), odometer = new JTextField("0"),
                date = new JTextField(LocalDate.now().toString()), qty = new JTextField("0"),
                cost = new JTextField("0");
        JComboBox<String> vehicle = new JComboBox<>();
        s.of(u.id(), "vehicle").forEach(v -> vehicle.addItem(v.title()));
        JComboBox<String> status = new JComboBox<>(new String[] { "Done", "Planned" });
        form.add(new JLabel(type.equals("vehicle") ? "Plate number" : "Details"));
        form.add(title);
        if (!type.equals("vehicle")) {
            form.add(new JLabel("Vehicle"));
            form.add(vehicle);
            form.add(new JLabel("Date (YYYY-MM-DD)"));
            form.add(date);
        }
        if (type.equals("fuel")) {
            form.add(new JLabel("Litres"));
            form.add(qty);
        }
        if (type.equals("part")) {
            form.add(new JLabel("Quantity"));
            form.add(qty);
        }
        if (!type.equals("vehicle")) {
            form.add(new JLabel("Cost (Rs)"));
            form.add(cost);
            form.add(new JLabel("Odometer (km)"));
            form.add(odometer);
            if (type.equals("service")) {
                form.add(new JLabel("Status"));
                form.add(status);
            }
        }
        JButton add = button("Add");
        form.add(new JLabel());
        form.add(add);
        add.addActionListener(ev -> {
            try {
                String name = title.getText().trim();
                if (name.isEmpty())
                    throw new IllegalArgumentException("Enter the details.");
                if (type.equals("vehicle")
                        && s.of(u.id(), "vehicle").stream().anyMatch(v -> v.title().equalsIgnoreCase(name)))
                    throw new IllegalArgumentException("That plate number is already added.");
                LocalDate d = type.equals("vehicle") ? LocalDate.now() : LocalDate.parse(date.getText().trim());
                boolean done = type.equals("vehicle") || status.getSelectedItem().equals("Done");
                if (done && d.isAfter(LocalDate.now()))
                    throw new IllegalArgumentException("A future date is only allowed for a planned service.");
                double q = (type.equals("part") || type.equals("fuel")) ? Double.parseDouble(qty.getText()) : 0,
                        c = type.equals("vehicle") ? 0 : Double.parseDouble(cost.getText());
                int km = Integer.parseInt(odometer.getText());
                if (q < 0 || c < 0 || km < 0)
                    throw new IllegalArgumentException("Numbers must be zero or greater.");
                String car = type.equals("vehicle") ? name : (String) vehicle.getSelectedItem();
                App.controller.add(new Models.Entry(s.newId(), u.id(), type, car, d, name, q, c, km, done));
                App.refresh();
            } catch (NumberFormatException ex) {
                notice(p, "Enter valid numbers for quantity, cost and odometer.");
            } catch (Exception ex) {
                notice(p, ex.getMessage());
            }
        });
        content.add(form);
        content.add(Box.createVerticalStrut(12));
        if (type.equals("vehicle"))
            content.add(table(new String[] { "Plate", "Km", "Action" }, s.of(u.id(), type), true));
        else
            content.add(table(new String[] { "Date", "Vehicle", "Details", type.equals("service") ? "Status" : "Qty",
                    "Cost", "Km", "Action" }, s.of(u.id(), type), true));
        p.add(new JScrollPane(content), BorderLayout.CENTER);
        return p;
    }

    static JPanel table(String[] cols, java.util.List<Models.Entry> entries, boolean actions) {
        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setOpaque(false);
        DefaultTableModel m = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        for (Models.Entry e : entries) {
            if (e.type().equals("vehicle"))
                m.addRow(new Object[] { e.title(), e.odometer(), "" });
            else {
                String state = e.done() ? "Done" : (e.date().isBefore(LocalDate.now()) ? "Overdue" : "Upcoming");
                m.addRow(new Object[] { e.date(), e.vehicle(), e.title(), e.type().equals("service") ? state : e.qty(),
                        money(e.cost()), e.odometer(), "" });
            }
        }
        JTable t = new JTable(m);
        t.setRowHeight(26);
        wrap.add(new JScrollPane(t), BorderLayout.CENTER);
        if (actions) {
            JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
            for (Models.Entry e : entries) {
                if (!e.done() && !e.type().equals("vehicle")) {
                    JButton done = new JButton("Mark done: " + e.title());
                    done.addActionListener(x -> {
                        try {
                            App.controller.update(e.markDone());
                            saveRefresh();
                        } catch (Exception ex) {
                            notice(wrap, ex.getMessage());
                        }
                    });
                    buttons.add(done);
                }
                JButton edit = new JButton("Edit: " + e.title());
                edit.addActionListener(x -> editEntry(e));
                buttons.add(edit);
                JButton del = new JButton("Delete: " + e.title());
                del.addActionListener(x -> {
                    try {
                        App.controller.delete(e.id(), e.userId());
                        saveRefresh();
                    } catch (Exception ex) {
                        notice(wrap, ex.getMessage());
                    }
                });
                buttons.add(del);
            }
            wrap.add(buttons, BorderLayout.SOUTH);
        }
        return wrap;
    }

    static int safeIndex(Models.Entry e) {
        return App.store.entries.indexOf(e);
    }

    static void saveRefresh() {
        try {
            App.store.save();
            App.refresh();
        } catch (Exception ex) {
            App.error(ex);
        }
    }

    static void editEntry(Models.Entry old) {
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        JTextField title = new JTextField(old.title()), vehicle = new JTextField(old.vehicle());
        JTextField date = new JTextField(old.date().toString()), qty = new JTextField(String.valueOf(old.qty()));
        JTextField cost = new JTextField(String.valueOf(old.cost())),
                km = new JTextField(String.valueOf(old.odometer()));
        JComboBox<String> status = new JComboBox<>(new String[] { "Done", "Planned" });
        status.setSelectedItem(old.done() ? "Done" : "Planned");
        form.add(new JLabel(old.type().equals("vehicle") ? "Plate number" : "Title"));
        form.add(title);
        if (!old.type().equals("vehicle")) {
            form.add(new JLabel("Vehicle"));
            form.add(vehicle);
            form.add(new JLabel("Date (YYYY-MM-DD)"));
            form.add(date);
        }
        if (old.type().equals("fuel") || old.type().equals("part")) {
            form.add(new JLabel("Quantity"));
            form.add(qty);
        }
        if (!old.type().equals("vehicle")) {
            form.add(new JLabel("Cost (Rs)"));
            form.add(cost);
        }
        form.add(new JLabel("Odometer (km)"));
        form.add(km);
        if (old.type().equals("service")) {
            form.add(new JLabel("Status"));
            form.add(status);
        }
        if (JOptionPane.showConfirmDialog(App.frame, form, "Edit record",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION)
            return;
        try {
            Models.Entry replacement = new Models.Entry(old.id(), old.userId(), old.type(),
                    old.type().equals("vehicle") ? title.getText().trim() : vehicle.getText().trim(),
                    old.type().equals("vehicle") ? old.date() : LocalDate.parse(date.getText().trim()),
                    title.getText().trim(),
                    old.type().equals("fuel") || old.type().equals("part") ? Double.parseDouble(qty.getText().trim())
                            : old.qty(),
                    old.type().equals("vehicle") ? 0 : Double.parseDouble(cost.getText().trim()),
                    Integer.parseInt(km.getText().trim()),
                    old.type().equals("service") ? status.getSelectedItem().equals("Done") : old.done());
            App.controller.update(replacement);
            App.refresh();
        } catch (NumberFormatException ex) {
            notice(App.frame, "Enter numbers in quantity, cost and odometer fields.");
        } catch (Exception ex) {
            notice(App.frame, ex.getMessage());
        }
    }

    static JPanel search(AutoCareController controller, Models.User user) {
        JPanel p = base("Search and sort records");
        JPanel body = new JPanel();
        body.setOpaque(false);
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        JPanel controls = card("Find records");
        controls.setLayout(new GridLayout(0, 2, 10, 8));
        JComboBox<String> criterion = new JComboBox<>(new String[] { "Title", "Vehicle", "Date" });
        JTextField query = new JTextField();
        JButton find = button("Linear search");
        JButton binary = new JButton("Binary search by date");
        controls.add(new JLabel("Search field"));
        controls.add(criterion);
        controls.add(new JLabel("Text / date"));
        controls.add(query);
        controls.add(find);
        controls.add(binary);
        JPanel sort = card("Sort results");
        sort.setLayout(new GridLayout(0, 2, 10, 8));
        JComboBox<String> sortBy = new JComboBox<>(new String[] { "Date", "Amount" });
        JComboBox<String> order = new JComboBox<>(new String[] { "Ascending", "Descending" });
        JButton sortButton = button("Sort");
        JButton undo = new JButton("Undo latest delete");
        sort.add(new JLabel("Sort by"));
        sort.add(sortBy);
        sort.add(new JLabel("Order"));
        sort.add(order);
        sort.add(sortButton);
        sort.add(undo);
        JPanel results = new JPanel(new BorderLayout());
        results.setBackground(Color.WHITE);
        results.setBorder(BorderFactory.createTitledBorder("Results"));
        JLabel empty = new JLabel("Choose a search or sort action to see records.", JLabel.CENTER);
        results.add(empty, BorderLayout.CENTER);
        Runnable showLinear = () -> {
            java.util.List<Models.Entry> list = controller.linearSearch(user.id(), (String) criterion.getSelectedItem(),
                    query.getText());
            showSearchResults(results, list);
        };
        find.addActionListener(e -> showLinear.run());
        binary.addActionListener(e -> {
            try {
                if (!criterion.getSelectedItem().equals("Date"))
                    throw new IllegalArgumentException("Choose Date as the search field first.");
                showSearchResults(results, controller.binarySearchDate(user.id(), query.getText()));
            } catch (Exception ex) {
                notice(p, ex instanceof java.time.format.DateTimeParseException ? "Enter a valid date as YYYY-MM-DD."
                        : ex.getMessage());
            }
        });
        sortButton.addActionListener(e -> showSearchResults(results,
                controller.sorted(user.id(), (String) sortBy.getSelectedItem(), order.getSelectedIndex() == 0)));
        undo.addActionListener(e -> {
            try {
                if (controller.undoDelete(user.id()))
                    App.refresh();
                else
                    notice(p, "There is no deleted record to restore.");
            } catch (Exception ex) {
                notice(p, ex.getMessage());
            }
        });
        body.add(controls);
        body.add(Box.createVerticalStrut(12));
        body.add(sort);
        body.add(Box.createVerticalStrut(12));
        body.add(results);
        p.add(body, BorderLayout.CENTER);
        return p;
    }

    static void showSearchResults(JPanel host, java.util.List<Models.Entry> entries) {
        host.removeAll();
        if (entries.isEmpty())
            host.add(new JLabel("No matching records.", JLabel.CENTER), BorderLayout.CENTER);
        else {
            DefaultTableModel model = new DefaultTableModel(
                    new String[] { "Date", "Type", "Vehicle", "Details", "Qty", "Cost", "Km" }, 0) {
                public boolean isCellEditable(int r, int c) {
                    return false;
                }
            };
            for (Models.Entry e : entries)
                model.addRow(new Object[] { e.date(), e.type(), e.vehicle(), e.title(), e.qty(), money(e.cost()),
                        e.odometer() });
            JTable table = new JTable(model);
            table.setRowHeight(25);
            host.add(new JScrollPane(table), BorderLayout.CENTER);
        }
        host.revalidate();
        host.repaint();
    }

    static JPanel feedback(Store s, Models.User u) {
        JPanel p = base("Tell us what you think");
        JPanel c = card("Feedback");
        JComboBox<Integer> rating = new JComboBox<>(new Integer[] { 5, 4, 3, 2, 1 });
        JTextArea text = new JTextArea(6, 40);
        field(c, "Rating", rating);
        field(c, "Comments", new JScrollPane(text));
        JButton send = button("Send feedback");
        send.addActionListener(e -> {
            if (text.getText().isBlank()) {
                notice(p, "Enter a comment.");
                return;
            }
            s.feedback.add(new Models.Feedback(u.code() + " " + u.name(), LocalDate.now(),
                    (Integer) rating.getSelectedItem(), text.getText().trim()));
            saveRefresh();
        });
        c.add(send);
        p.add(c, BorderLayout.CENTER);
        return p;
    }

    static JPanel admin(Store s, AutoCareController controller) {
        JPanel p = base("Admin dashboard");
        JPanel body = new JPanel();
        body.setOpaque(false);
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        int vehicleCount = 0, pending = 0;
        double total = 0, week = 0, month = 0;
        LocalDate today = LocalDate.now();
        for (Models.Entry e : s.entries) {
            if (e.type().equals("vehicle"))
                vehicleCount++;
            if (e.type().equals("service") && !e.done())
                pending++;
            if (e.done()) {
                Expense expense = Expense.fromEntry(e);
                total += expense.amount();
                if (!expense.date().isBefore(today.minusDays(6)))
                    week += expense.amount();
                if (expense.date().getYear() == today.getYear() && expense.date().getMonth() == today.getMonth())
                    month += expense.amount();
            }
        }
        JPanel kpis = new JPanel(new GridLayout(1, 5, 10, 10));
        kpis.setOpaque(false);
        String[] labels = { "Members", "Vehicles", "All records", "Pending service", "This month" };
        String[] values = { "" + s.users.size(), "" + vehicleCount, "" + s.entries.size(), "" + pending, money(month) };
        for (int i = 0; i < labels.length; i++) {
            JPanel c = card(labels[i]);
            JLabel v = new JLabel(values[i]);
            v.setFont(new Font("SansSerif", Font.BOLD, 19));
            c.add(v);
            kpis.add(c);
        }
        body.add(kpis);
        body.add(Box.createVerticalStrut(14));
        body.add(new JLabel("Spending: last 7 days " + money(week) + "    |    This month " + money(month)
                + "    |    All time " + money(total)));
        body.add(Box.createVerticalStrut(14));
        body.add(new JLabel("Recently added records (queue)"));
        java.util.List<Models.Entry> recent = controller.recent(10);
        DefaultTableModel rm = new DefaultTableModel(new String[] { "Date", "Type", "Vehicle", "Details", "Cost" }, 0);
        for (int i = recent.size() - 1; i >= 0; i--) {
            Models.Entry e = recent.get(i);
            rm.addRow(new Object[] { e.date(), e.type(), e.vehicle(), e.title(), money(e.cost()) });
        }
        JTable recentTable = new JTable(rm);
        recentTable.setRowHeight(25);
        body.add(new JScrollPane(recentTable));
        body.add(Box.createVerticalStrut(14));
        body.add(new JLabel("Members"));
        DefaultTableModel m = new DefaultTableModel(
                new String[] { "ID", "Name", "Email", "Servicing", "Parts", "Fuel" }, 0);
        for (Models.User u : s.users)
            if (!u.admin())
                m.addRow(new Object[] { u.code(), u.name(), u.email(), money(s.total(u.id(), "service")),
                        money(s.total(u.id(), "part")), money(s.total(u.id(), "fuel")) });
        body.add(new JScrollPane(new JTable(m)));
        p.add(new JScrollPane(body), BorderLayout.CENTER);
        return p;
    }

    static JPanel info(String title, String text) {
        JPanel p = base(title);
        JPanel c = card(title);
        JTextArea message = new JTextArea(text);
        message.setEditable(false);
        message.setLineWrap(true);
        message.setWrapStyleWord(true);
        message.setOpaque(false);
        c.add(message);
        p.add(c, BorderLayout.CENTER);
        return p;
    }
}
