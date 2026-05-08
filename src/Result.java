import javax.swing.*;
import java.sql.*;

public class Result extends JFrame {

    public Result() {
        setTitle("Results - Voting System");
        setSize(300, 300);
        setLayout(null);

        JLabel title = new JLabel("Election Results");
        title.setBounds(80, 10, 150, 25);
        add(title);

        loadResults(); // load data BEFORE showing UI

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setBounds(90, 220, 120, 30);
        add(logoutBtn);

        logoutBtn.addActionListener(e -> {
            new Login();
            dispose();
        });

        setVisible(true); // MUST be last
    }

    // ---------------- LOAD RESULTS ----------------

    void loadResults() {
        try {
            Connection con = DBconnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT c.name, COUNT(v.vote_id) AS total_votes " +
                            "FROM candidates c " +
                            "LEFT JOIN votes v ON c.candidate_id = v.candidate_id " +
                            "AND v.election_id = c.election_id " +
                            "WHERE c.election_id = ? " +
                            "GROUP BY c.candidate_id"
            );

            ps.setInt(1, 3); // IMPORTANT: match your DB

            ResultSet rs = ps.executeQuery();

            int y = 50;
            boolean hasData = false;

            while (rs.next()) {
                hasData = true;

                String name = rs.getString("name");
                int votes = rs.getInt("total_votes");

                // DEBUG (you can remove later)
                System.out.println(name + " : " + votes);

                JLabel label = new JLabel(name + " : " + votes + " votes");
                label.setBounds(50, y, 200, 25);
                add(label);

                y += 40;
            }

            if (!hasData) {
                JLabel label = new JLabel("No results found");
                label.setBounds(70, 80, 200, 25);
                add(label);
            }

            revalidate();
            repaint();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}