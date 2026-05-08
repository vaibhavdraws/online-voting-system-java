import javax.swing.*;
import java.sql.*;

public class Vote extends JFrame {

    int userId;

    public Vote(int userId) {
        this.userId = userId;

        setTitle("Vote - Voting System");
        setSize(300, 300);
        setLayout(null);

        JLabel title = new JLabel("Select Candidate");
        title.setBounds(80, 10, 150, 25);
        add(title);

        loadCandidates();

        setVisible(true);
    }

    // ---------------- LOAD CANDIDATES ----------------

    void loadCandidates() {
        try {
            Connection con = DBconnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                    "SELECT candidate_id, name FROM candidates WHERE election_id=3"
            );

            int y = 50;

            while (rs.next()) {
                int cid = rs.getInt("candidate_id");
                String name = rs.getString("name");

                JButton btn = new JButton(name);
                btn.setBounds(50, y, 200, 30);

                btn.addActionListener(e -> castVote(cid));

                add(btn);
                y += 50;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------------- CAST VOTE ----------------

    void castVote(int candidateId) {
        try {
            Connection con = DBconnection.getConnection();

            // insert vote
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO votes (voter_id, candidate_id, election_id) VALUES (?, ?, 3)"
            );
            ps.setInt(1, userId);
            ps.setInt(2, candidateId);
            ps.executeUpdate();

            // update voter status
            PreparedStatement ps2 = con.prepareStatement(
                    "UPDATE voters SET has_voted = true WHERE voter_id=?"
            );
            ps2.setInt(1, userId);
            ps2.executeUpdate();

            JOptionPane.showMessageDialog(this, "Vote Cast Successfully");

            new Result();
            dispose();

        } catch (SQLIntegrityConstraintViolationException e) {
            JOptionPane.showMessageDialog(this, "You already voted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}