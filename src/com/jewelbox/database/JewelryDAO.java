package com.jewelbox.database;

import com.jewelbox.model.Jewelry;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JewelryDAO {

    // Получить все украшения
    public List<Jewelry> getAllJewelry() {
        List<Jewelry> jewelryList = new ArrayList<>();
        String sql = "SELECT * FROM jewelry ORDER BY name";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Jewelry jewelry = resultSetToJewelry(rs);
                jewelryList.add(jewelry);
            }

        } catch (SQLException e) {
            System.err.println("Ошибка при получении украшений: " + e.getMessage());
        }

        return jewelryList;
    }

    // Получить украшение по ID
    public Jewelry getJewelryById(int id) {
        String sql = "SELECT * FROM jewelry WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return resultSetToJewelry(rs);
            }

        } catch (SQLException e) {
            System.err.println("Ошибка при получении украшения: " + e.getMessage());
        }

        return null;
    }

    // Поиск по фильтрам
    public List<Jewelry> searchJewelry(String material, String type, double maxPrice) {
        List<Jewelry> jewelryList = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM jewelry WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (material != null && !material.equals("Все")) {
            sql.append(" AND material = ?");
            params.add(material);
        }

        if (type != null && !type.equals("Все")) {
            sql.append(" AND type = ?");
            params.add(type);
        }

        if (maxPrice > 0) {
            sql.append(" AND price <= ?");
            params.add(maxPrice);
        }

        sql.append(" ORDER BY price");

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }

            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                jewelryList.add(resultSetToJewelry(rs));
            }

        } catch (SQLException e) {
            System.err.println("Ошибка при поиске украшений: " + e.getMessage());
        }

        return jewelryList;
    }

    // Обновить количество на складе
    public boolean updateStock(int jewelryId, int quantityChange) {
        String sql = "UPDATE jewelry SET stock_quantity = stock_quantity - ? WHERE id = ? AND stock_quantity >= ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, quantityChange);
            pstmt.setInt(2, jewelryId);
            pstmt.setInt(3, quantityChange);

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Ошибка при обновлении запасов: " + e.getMessage());
            return false;
        }
    }

    // Вспомогательный метод для преобразования ResultSet в Jewelry
    private Jewelry resultSetToJewelry(ResultSet rs) throws SQLException {
        Jewelry jewelry = new Jewelry();
        jewelry.setId(rs.getInt("id"));
        jewelry.setName(rs.getString("name"));
        jewelry.setType(rs.getString("type"));
        jewelry.setMaterial(rs.getString("material"));
        jewelry.setPrice(rs.getDouble("price"));
        jewelry.setDescription(rs.getString("description"));
        jewelry.setImagePath(rs.getString("image_path"));
        jewelry.setStockQuantity(rs.getInt("stock_quantity"));
        return jewelry;
    }
}