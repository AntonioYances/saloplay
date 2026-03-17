package org.example.dao;

import org.example.config.DatabaseConfig;
import org.example.model.Sport;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SportDao {

    public List<Sport> findAll() throws SQLException {
        String sql = "SELECT id, name FROM sports ORDER BY id";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            List<Sport> list = new ArrayList<>();
            while (rs.next()) {
                list.add(new Sport(rs.getInt("id"), rs.getString("name")));
            }
            return list;
        }
    }

    public Sport findById(int id) throws SQLException {
        String sql = "SELECT id, name FROM sports WHERE id = ?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Sport(rs.getInt("id"), rs.getString("name"));
                }
                return null;
            }
        }
    }

    public void insert(Sport sport) throws SQLException {
        String sql = "INSERT INTO sports (name) VALUES (?)";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, sport.getName());
            ps.executeUpdate();
        }
    }

    public boolean update(Sport sport) throws SQLException {
        String sql = "UPDATE sports SET name = ? WHERE id = ?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, sport.getName());
            ps.setInt(2, sport.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM sports WHERE id = ?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
