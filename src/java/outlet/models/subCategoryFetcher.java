/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package outlet.models;

import java.sql.Connection;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

/**
 *
 * @author october
 */
public class subCategoryFetcher implements Model {

    @Override
    public void businessLogic(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String category = req.getParameter("category");
        String driver = "com.mysql.cj.jdbc.Driver";
        try {
            //res.getWriter().println(category);
            MyDAO dao = new MyDAO();
            Connection con = dao.toConnect(driver);
            //res.getWriter().println("*");
            String query = "SELECT product_category_id FROM category_table WHERE product_cat_name='" + category + "';";

            PreparedStatement pps = con.prepareStatement(query);
            //res.getWriter().println("*");
            //res.getWriter().println("***");
            ResultSet rs = dao.toFetch(pps);
            //res.getWriter().println("***");
            rs.next();
            String catUid = rs.getString("product_category_id");
            //res.getWriter().println(catUid);

            String query1 = "SELECT product_subcategory_name FROM subcategory_table WHERE product_category_id = " + catUid + ";";

            PreparedStatement pps1 = con.prepareStatement(query1);
            ResultSet rs1 = dao.toFetch(pps1);
            
            JSONArray jarr = new JSONArray();
            JSONObject j = new JSONObject();
            res.getWriter().println(rs1.getString("product_subcategory_name"));
            
            //res.getWriter().println("*****");
            
            while (rs1.next()) {
                jarr.add(rs1.getString("product_subcategory_name"));
            }

            
            j.put("sub",jarr);
            
            String jsonString = j.toJSONString();
            
            res.getWriter().println(jsonString);

        } catch (ClassNotFoundException | SQLException err) {
            err.getStackTrace();
        }
    }
}
