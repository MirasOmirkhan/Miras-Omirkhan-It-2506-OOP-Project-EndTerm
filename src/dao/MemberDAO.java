package dao;

import models.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MemberDAO {
    private String url = "jdbc:postgresql://localhost:5432/gym_db";
    private String user = "postgres"; //
    private String pass = "lolitour123"; //

    // 1. ADD MEMBER
    public void add(String name, int age, double fee, String trainer) {
        try {
            Connection conn = DriverManager.getConnection(url, user, pass);
            String sql = "INSERT INTO members (name, age, fee, trainer) VALUES (?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setInt(2, age);
            pstmt.setDouble(3, fee);
            pstmt.setString(4, trainer);
            pstmt.executeUpdate();
            conn.close();
            System.out.println("Saved!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 2. VIEW ALL
    public List<Member> getAll() {
        List<Member> list = new ArrayList<>();
        try {
            Connection conn = DriverManager.getConnection(url, user, pass);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM members ORDER BY id");
            while (rs.next()) {
                list.add(new PremiumMember(rs.getInt("id"), rs.getString("name"),
                        rs.getInt("age"), rs.getDouble("fee"), rs.getString("trainer")));
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 3. VIEW REGULAR ONLY
    public List<Member> getRegularOnly() {
        List<Member> list = new ArrayList<>();
        try {
            Connection conn = DriverManager.getConnection(url, user, pass);
            String sql = "SELECT * FROM members WHERE trainer = 'None' OR trainer IS NULL";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(new PremiumMember(rs.getInt("id"), rs.getString("name"),
                        rs.getInt("age"), rs.getDouble("fee"), rs.getString("trainer")));
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 4. VIEW PREMIUM ONLY
    public List<Member> getPremiumOnly() {
        List<Member> list = new ArrayList<>();
        try {
            Connection conn = DriverManager.getConnection(url, user, pass);
            String sql = "SELECT * FROM members WHERE trainer != 'None' AND trainer IS NOT NULL";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(new PremiumMember(rs.getInt("id"), rs.getString("name"),
                        rs.getInt("age"), rs.getDouble("fee"), rs.getString("trainer")));
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 5. UPDATE MEMBER
    public void update(int id, String name, int age, double fee, String trainer) {
        try {
            Connection conn = DriverManager.getConnection(url, user, pass);
            String sql = "UPDATE members SET name=?, age=?, fee=?, trainer=? WHERE id=?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setInt(2, age);
            pstmt.setDouble(3, fee);
            pstmt.setString(4, trainer);
            pstmt.setInt(5, id);
            pstmt.executeUpdate();
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 6. DELETE MEMBER
    public void delete(int id) {
        try {
            Connection conn = DriverManager.getConnection(url, user, pass);
            PreparedStatement pstmt = conn.prepareStatement("DELETE FROM members WHERE id = ?");
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 7. SEARCH BY NAME
    public List<Member> search(String name) {
        List<Member> results = new ArrayList<>();
        try {
            Connection conn = DriverManager.getConnection(url, user, pass);
            PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM members WHERE name ILIKE ?");
            pstmt.setString(1, "%" + name + "%");
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                results.add(new PremiumMember(rs.getInt("id"), rs.getString("name"),
                        rs.getInt("age"), rs.getDouble("fee"), rs.getString("trainer")));
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return results;
    }

    // 8. SEARCH BY TRAINER
    public List<Member> searchByTrainer(String tName) {
        List<Member> results = new ArrayList<>();
        try {
            Connection conn = DriverManager.getConnection(url, user, pass);
            PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM members WHERE trainer ILIKE ?");
            pstmt.setString(1, "%" + tName + "%");
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                results.add(new PremiumMember(rs.getInt("id"), rs.getString("name"),
                        rs.getInt("age"), rs.getDouble("fee"), rs.getString("trainer")));
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return results;
    }

    // 9. SEARCH BY FEE (NEW! Week 8)
    public List<Member> searchByFee(double minFee) {
        List<Member> results = new ArrayList<>();
        try {
            Connection conn = DriverManager.getConnection(url, user, pass);
            PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM members WHERE fee >= ?");
            pstmt.setDouble(1, minFee);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                results.add(new PremiumMember(rs.getInt("id"), rs.getString("name"),
                        rs.getInt("age"), rs.getDouble("fee"), rs.getString("trainer")));
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return results;
    }

    // 10. SEARCH BY AGE RANGE (NEW! Week 8)
    public List<Member> searchByAgeRange(int min, int max) {
        List<Member> results = new ArrayList<>();
        try {
            Connection conn = DriverManager.getConnection(url, user, pass);
            PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM members WHERE age BETWEEN ? AND ?");
            pstmt.setInt(1, min);
            pstmt.setInt(2, max);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                results.add(new PremiumMember(rs.getInt("id"), rs.getString("name"),
                        rs.getInt("age"), rs.getDouble("fee"), rs.getString("trainer")));
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return results;
    }
}