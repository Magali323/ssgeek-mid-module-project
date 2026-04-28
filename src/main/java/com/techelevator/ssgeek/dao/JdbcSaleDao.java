package com.techelevator.ssgeek.dao;

import com.techelevator.ssgeek.exception.DaoException;
import com.techelevator.ssgeek.model.Sale;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

public class JdbcSaleDao implements SaleDao {
    private JdbcTemplate jdbcTemplate;

    public  JdbcSaleDao(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public Sale getSaleById(int saleId) {
        Sale sale = null;
        String sql = " SELECT * \n" +
                "FROM sale\n" +
                "WHERE sale_id = ?; ";
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, saleId);
        if(results.next()){
            sale = mapRowToSale(results);
        }
        return sale;
    }

    @Override
    public List<Sale> getUnshippedSales() {
        List<Sale> saleList = new ArrayList<>();
        SqlRowSet results = jdbcTemplate.queryForRowSet("SELECT *\n" +
                "FROM sale\n" +
                "WHERE ship_date = ?"+
                "ORDER BY sale_id"
                );
        while(results.next()){
            saleList.add(mapRowToSale(results));
        }
        return saleList;
    }

    @Override
    public List<Sale> getSalesByCustomerId(int customerId) {
        List<Sale> saleList = new ArrayList<>();
        SqlRowSet results = jdbcTemplate.queryForRowSet(" SELECT *\n" +
                "FROM sale\n" +
                "WHERE customer_id = ?"+
                "ORDER BY sale_id");
        while(results.next()){
            saleList.add(mapRowToSale(results));
        }

        return saleList;
    }

    @Override
    public List<Sale> getSalesByProductId(int productId) {
        List<Sale> saleList = new ArrayList<>();
        SqlRowSet results = jdbcTemplate.queryForRowSet("SELECT * FROM sale "+
                "JOIN lineItem ON sale.sale_id = lineItem.sale_id"+
                "WHERE lineItem.product_id = ?"+
                "ORDER BY sale_id");
        while(results.next()){
            saleList.add(mapRowToSale(results));
        }

        return saleList;
    }

    @Override
    public Sale createSale(Sale newSale) {
        String sql = " INSERT INTO sale(customer_id) VALUES (?) RETURNING sale_id";
        try{
            int sale_id = jdbcTemplate.queryForObject(sql, Integer.class, newSale.getCustomerName());
            return getSaleById(sale_id);
        } catch (DataAccessException ex) {
            throw new DaoException("Error creating a sale", ex);
        }
    }

    @Override
    public Sale updateSale(Sale updatedSale) {
        String sql = "UPDATE sale " +
                "SET customer_id = ? " +
                "WHERE sale_id = ?;";
        try {
            jdbcTemplate.update(sql, updatedSale.getCustomerName(), updatedSale.getSaleId());
            return getSaleById(updatedSale.getSaleId());
        }catch (DataAccessException ex){
            throw new DaoException("Error updating sale: " + updatedSale.getSaleId(), ex);
        }
    }

    @Override
    public int deleteSaleById(int saleId) {
        String sql = " DELETE FROM sale WHERE sale_id = ?;";
        try{
            return jdbcTemplate.update(sql, saleId);
        } catch (CannotGetJdbcConnectionException ex){
            throw new DaoException("Unable to connect to server or database", ex);
        } catch (DataIntegrityViolationException ex){
            throw new DaoException("Data integrity violation", ex);
        }
    }

    private Sale mapRowToSale(SqlRowSet rowSet) {
        Sale sale = new Sale();
        sale.setSaleId(rowSet.getInt("sale_id"));
        sale.setCustomerId(rowSet.getInt("customer_id"));
        sale.setSaleDate(rowSet.getDate("sale_date").toLocalDate());
        sale.setShipDate(rowSet.getDate("ship_date").toLocalDate());
        return sale;
    }

}
