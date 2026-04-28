package com.techelevator.ssgeek.dao;

import com.techelevator.ssgeek.model.Customer;
import org.junit.Assert;
import org.junit.Before;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;


@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class JdbcCustomerDaoTest extends BaseDaoTests {

    private static final Customer CUSTOMER_1 =
            new Customer(1, "Customer 1");
    private static final Customer CUSTOMER_2 =
            new Customer(2, "Customer 2");

    private JdbcCustomerDao dao;

    @Before
    public void setup(){
        dao = new JdbcCustomerDao(dataSource);
    }


    @Test
    public void getCustomerById_with_valid_id_returns_correct_customer(){
        Customer customer = dao.getCustomerById(CUSTOMER_1.getCustomerId());
        Assert.assertNotNull("Can't be null", customer);
        Assert.assertEquals("Customer should match", CUSTOMER_1.getCustomerId(), customer.getCustomerId());
        assertCustomersMatch(CUSTOMER_1, customer);
    }

    @Test
    public void getCustomerById_with_invalid_id_returns_null_timesheet(){
        int invalidID = 6;
        Customer customer = dao.getCustomerById(invalidID);
        Assert.assertNull("Customer returns null for invalid ID ", customer);
    }


    @Test
    public void createCustomer_creates_customer(){
        Customer newCustomer = new Customer();
        newCustomer.setCustomerId(5);
        newCustomer.setName("Customer 5");
        newCustomer.setStreetAddress1("Addr 5-1");
        newCustomer.setStreetAddress2("Addr 5-5");
        newCustomer.setCity("City 5");
        newCustomer.setState("S5");
        newCustomer.setZipCode("55555");
        Customer createdCustomer = dao.createCustomer(newCustomer);
        int newId1 = createdCustomer.getCustomerId();
        Customer retrieved = dao.getCustomerById(newId1);
        Assert.assertNotEquals(0, createdCustomer.getCustomerId());
        Assert.assertEquals(newCustomer.getCustomerId(), retrieved.getCustomerId());
        assertCustomersMatch(newCustomer, createdCustomer);

    }



    










    private void assertCustomersMatch(Customer expected, Customer actual){
        Assert.assertEquals(expected.getCustomerId(), actual.getCustomerId());
        Assert.assertEquals(expected.getName(), actual.getName());
        Assert.assertEquals(expected.getStreetAddress1(), actual.getStreetAddress1());
        Assert.assertEquals(expected.getStreetAddress2(), actual.getStreetAddress2());
        Assert.assertEquals(expected.getCity(), actual.getCity());
        Assert.assertEquals(expected.getState(), actual.getState());
        Assert.assertEquals(expected.getZipCode(), actual.getZipCode());

    }













}



