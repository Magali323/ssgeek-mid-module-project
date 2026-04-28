package com.techelevator.ssgeek.dao;

import com.techelevator.ssgeek.exception.DaoException;
import com.techelevator.ssgeek.model.Customer;
import org.apache.commons.dbcp2.BasicDataSource;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

public class JdbcCustomerDao implements CustomerDao {

    private JdbcTemplate jdbcTemplate;

    public JdbcCustomerDao(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }


    @Override
    public Customer getCustomerById(int customerId) {
        Customer customer = null;
       String sql = " SELECT *\n" +
               "FROM customer\n " +
               "WHERE customer_id = ?;";
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, customerId);
        if(results.next()){
            customer = mapRowToCustomer(results);
        }

        return customer;
    }

    @Override
    public List<Customer> getCustomers() {
        List<Customer> customerList = new ArrayList<>();
        SqlRowSet results = jdbcTemplate.queryForRowSet("SELECT * FROM customer");
        while(results.next()){
            customerList.add(mapRowToCustomer(results));
        }
        return customerList;
    }

    @Override
    public Customer createCustomer(Customer newCustomer) {
        String sql = "INSERT INTO  customer(name) VALUES(?) RETURNING customer_id ";

        try{
            int customer_id = jdbcTemplate.queryForObject(sql, Integer.class, newCustomer.getName());
            return getCustomerById(customer_id);
        }catch (DataAccessException ex) {
            throw new DaoException("Error creating a customer", ex);
        }
    }

    @Override
    public Customer updateCustomer(Customer updatedCustomer) {
        String sql = "UPDATE customer " +
                "SET name = ? " +
                "WHERE customer_id = ?";
        try{
            jdbcTemplate.update(sql, updatedCustomer.getName(), updatedCustomer.getCustomerId());
            return getCustomerById(updatedCustomer.getCustomerId());
        } catch (DataAccessException ex){
            throw new DaoException("Error updating customer: " + updatedCustomer.getCustomerId(), ex);
        }

    }

    private Customer mapRowToCustomer(SqlRowSet rowSet){
        Customer customer = new Customer();
        customer.setCustomerId(rowSet.getInt("customer_id"));
        customer.setName(rowSet.getString("name"));
        customer.setStreetAddress1(rowSet.getString("street_address1"));
        customer.setStreetAddress2(rowSet.getString("street_address2"));
        customer.setCity(rowSet.getString("city"));
        customer.setState(rowSet.getString("state"));
        customer.setZipCode(rowSet.getString("zip_code"));
        return customer;
    }



}
