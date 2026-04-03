/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repository;

import Models.Tree;
import connect.DBConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author vongk
 */
public class TreeRepository {

    public List<Tree> getAllTrees() {
        List<Tree> list = new ArrayList<>();
        String sql = "SELECT * FROM tree";
        
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Tree tree = new Tree();
                tree.setNodeId(rs.getInt("node_id"));
                tree.setNodeName(rs.getString("node_name"));
                // Xử lý parent_id có thể là NULL
                int parentId = rs.getInt("parent_id");
                tree.setParentId(rs.wasNull() ? null : parentId);
                tree.setLevel(rs.getInt("level"));
                list.add(tree);
            }
        } catch (SQLException e) {
            System.out.println("Lỗi truy vấn danh sách tree: " + e.getMessage());
        }
        return list;
    }
}
