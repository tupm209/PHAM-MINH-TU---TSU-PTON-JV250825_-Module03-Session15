package business;

import database.ConnDB;
import validation.Validator;

import java.sql.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class ProductManager {
    private static final List<Product> products = new ArrayList<>();

    public void getAllProducts() {
        Connection conn = null;
        products.clear();
        try {
            conn = ConnDB.openConnection();
            if(conn != null){
                conn.setAutoCommit(false);
                CallableStatement call = conn.prepareCall("{call get_all_products()}");
                ResultSet rs = call.executeQuery();
                while (rs.next()){
                    Product product = new Product(
                            rs.getInt("product_id"),
                            rs.getString("product_name"),
                            rs.getFloat("product_price"),
                            rs.getString("product_title"),
                            rs.getDate("product_created").toLocalDate(),
                            rs.getString("product_catalog"),
                            rs.getBoolean("product_status")
                    );
                    products.add(product);
                }
                conn.commit();
            }

        } catch (SQLException e) {
            try{
                conn.rollback();
                System.out.println("Đã xảy ra lỗi");
            }catch (SQLException ex){
                ex.printStackTrace();
            }
        } finally {
            ConnDB.closeConnection(conn);
        }

        if (products.isEmpty()){
            System.out.println("Danh sách trống");
        }else{
            System.out.println("Danh sách sản phẩm:");
            products.forEach(System.out::println);
        }
    }

    public void addProduct(Scanner sc){
        Connection conn = null;
        Product product = new Product();
        product.inputData(sc);
        try {
            conn = ConnDB.openConnection();
            if(conn != null){
                conn.setAutoCommit(false);
                CallableStatement call = conn.prepareCall("{call add_product(?,?,?,?,?,?)}");
                call.setString(1, product.getName());
                call.setFloat(2, product.getPrice());
                call.setString(3, product.getTitle());
                call.setDate(4, Date.valueOf(product.getCreated()));
                call.setString(5, product.getCatalog());
                call.setBoolean(6, product.isStatus());
                boolean rs = call.executeUpdate() > 0;
                if(rs){
                    System.out.println("Thêm mới sản phẩm thành công");
                    products.add(product);
                    conn.commit();
                }
            }
        } catch (SQLException e) {
            try{
                conn.rollback();
                System.out.println("Đã xảy ra lỗi");
            }catch (SQLException ex){
                ex.printStackTrace();
            }
        } finally {
            ConnDB.closeConnection(conn);
        }
    }

    public Product findProductById(int id){
        Connection conn = null;
        try {
            conn = ConnDB.openConnection();
            if(conn != null){
                conn.setAutoCommit(false);
                CallableStatement call = conn.prepareCall("{call find_product_by_id(?)}");
                call.setInt(1, id);
                ResultSet rs = call.executeQuery();
                if(rs.next()){
                    return new Product(
                            rs.getInt("product_id"),
                            rs.getString("product_name"),
                            rs.getFloat("product_price"),
                            rs.getString("product_title"),
                            rs.getDate("product_created").toLocalDate(),
                            rs.getString("product_catalog"),
                            rs.getBoolean("product_status")
                    );
                }
                conn.commit();
            }
        } catch (SQLException e) {
            try{
                conn.rollback();
                System.out.println("Đã xảy ra lỗi");
            }catch (SQLException ex){
                ex.printStackTrace();
            }
        } finally {
            ConnDB.closeConnection(conn);
        }
        return null;
    }

    public void updateProduct(Scanner sc){
        Connection conn = null;
        int id = Validator.getInt(sc, "Nhập id sản phẩm muốn cập nhật: ");
        Product foundProduct = findProductById(id);
        if(foundProduct != null){
            foundProduct.inputData(sc);
            try {
                conn = ConnDB.openConnection();
                if(conn != null){
                    conn.setAutoCommit(false);
                    CallableStatement call = conn.prepareCall("{call update_product_by_id(?,?,?,?,?,?,?)}");
                    call.setInt(1, foundProduct.getId());
                    call.setString(2, foundProduct.getName());
                    call.setFloat(3, foundProduct.getPrice());
                    call.setString(4, foundProduct.getTitle());
                    call.setDate(5, Date.valueOf(foundProduct.getCreated()));
                    call.setString(6, foundProduct.getCatalog());
                    call.setBoolean(7, foundProduct.isStatus());
                    boolean rs = call.executeUpdate() > 0;
                    if(rs){
                        System.out.println("Cập nhật sản phẩm thành công");
                        conn.commit();
                    }
                }
            } catch (SQLException e) {
                try{
                    conn.rollback();
                    System.out.println("Đã xảy ra lỗi");
                }catch (SQLException ex){
                    ex.printStackTrace();
                }
            } finally {
                ConnDB.closeConnection(conn);
            }
        }else{
            System.out.println("Không tìm thấy sản phẩm");
        }

    }

    public void deleteProduct(Scanner sc){
        Connection conn = null;
        int id = Validator.getInt(sc, "Nhập id sản phẩm muốn xóa: ");
        Product foundProduct = findProductById(id);
        if(foundProduct != null){
            try {
                conn = ConnDB.openConnection();
                if(conn != null){
                    conn.setAutoCommit(false);
                    CallableStatement call = conn.prepareCall("{call delete_product_by_id(?)}");
                    call.setInt(1, foundProduct.getId());
                    boolean rs = call.executeUpdate() > 0;
                    if(rs){
                        System.out.println("Xóa sản phẩm thành công");
                        conn.commit();
                    }
                }
            } catch (SQLException e) {
                try{
                    conn.rollback();
                    System.out.println("Đã xảy ra lỗi");
                }catch (SQLException ex){
                    ex.printStackTrace();
                }
            } finally {
                ConnDB.closeConnection(conn);
            }
        }else{
            System.out.println("Không tìm thấy sản phẩm");
        }
    }

    public void findProductsByName(Scanner sc){
        Connection conn = null;
        String inputName = Validator.getString(sc, "Nhập tên sản phẩm muốn tìm: ");
        List<Product> findList = new ArrayList<>();

        try {
            conn = ConnDB.openConnection();
            if(conn != null){
                conn.setAutoCommit(false);
                CallableStatement call = conn.prepareCall("{call get_product_by_name(?)}");
                call.setString(1, inputName);
                ResultSet rs = call.executeQuery();
                while (rs.next()){
                    Product product = new Product(
                            rs.getInt("product_id"),
                            rs.getString("product_name"),
                            rs.getFloat("product_price"),
                            rs.getString("product_title"),
                            rs.getDate("product_created").toLocalDate(),
                            rs.getString("product_catalog"),
                            rs.getBoolean("product_status")
                    );
                    findList.add(product);
                }

                if(findList.isEmpty()){
                    System.out.println("Không tìm thấy sản phẩm chứa tên: " + inputName);
                }else{
                    conn.commit();
                    findList.forEach(System.out::println);
                }
            }
        } catch (SQLException e) {
            try{
                conn.rollback();
                System.out.println("Đã xảy ra lỗi");
            }catch (SQLException ex){
                ex.printStackTrace();
            }
        } finally {
            ConnDB.closeConnection(conn);
        }
    }

    public void sortProductsAscOrderPrice(){
        products.stream()
                .sorted(Comparator.comparing(Product::getPrice))
                .forEach(System.out::println);
    }
}
