package com.techelevator.ssgeek.dao;

import com.techelevator.ssgeek.exception.DaoException;
import com.techelevator.ssgeek.model.Product;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class JdbcProductDao implements ProductDao {
    private JdbcTemplate jdbcTemplate;

    public JdbcProductDao(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public Product getProductById(int productId) {
        Product product = null;
        String sql = "SELECT * \n" +
                "FROM product \n" +
                "WHERE product_id = ?;";
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, productId);
        if(results.next()){
            product = mapRowToProduct(results);
        }

        return product;
    }

    @Override
    public List<Product> getProducts() {
        List<Product> productList = new ArrayList<>();
        SqlRowSet results = jdbcTemplate.queryForRowSet("SELECT * FROM product");
        while(results.next()){
            productList.add(mapRowToProduct(results));
        }
        return productList;
    }

    @Override
    public List<Product> getProductsWithNoSales() {
        List<Product> productList = new ArrayList<>();
        SqlRowSet results = jdbcTemplate.queryForRowSet("SELECT * FROM product "+
                "LEFT JOIN lineItem ON product.product_id = lineItem.product_id"+
                "LEFT JOIN sale ON lineItem.sale_id = sale.sale_id"+
                "WHERE sale.sale_id = ?");
        while(results.next()){
            productList.add(mapRowToProduct(results));
        }
        return productList;
    }

    @Override
    public Product createProduct(Product newProduct) {
        String sql = "INSERT INTO product(name) VALUES(?) RETURNING product_id ";
        try {
            int product_id = jdbcTemplate.queryForObject(sql, Integer.class, newProduct.getName());
            return getProductById(product_id);
        } catch (DataAccessException ex) {
            throw new DaoException("Error creating a product", ex);
        }
    }

    @Override
    public Product updateProduct(Product updatedProduct) {
        String sql = "UPDATE product " +
                " SET name = ? " +
                "WHERE product_id = ?;";
        try{
            jdbcTemplate.update(sql, updatedProduct.getName(), updatedProduct.getProductId());
            return getProductById(updatedProduct.getProductId());
        } catch (DataAccessException ex){
            throw new DaoException("Error updating product: " + updatedProduct.getProductId(), ex);
        }
    }

    @Override
    public int deleteProductById(int productId) {
        String sql = " DELETE FROM product WHERE product_id = ?;";
        try{
            return jdbcTemplate.update(sql, productId);
        } catch (CannotGetJdbcConnectionException ex){
            throw new DaoException("Unable to connect to server or database", ex);
        }catch (DataIntegrityViolationException ex){
            throw new DaoException("Data integrity violation", ex);
        }
    }

    private Product mapRowToProduct(SqlRowSet rowSet){
        Product product = new Product();
        product.setProductId(rowSet.getInt("product_id"));
        product.setName(rowSet.getString("name"));
        product.setDescription(rowSet.getString("description"));
        product.setPrice(BigDecimal.valueOf(rowSet.getInt("price")));
        product.setImageName(rowSet.getString("image_name"));
        return product;
    }
}
