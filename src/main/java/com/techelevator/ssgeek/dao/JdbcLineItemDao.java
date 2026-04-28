package com.techelevator.ssgeek.dao;

import com.techelevator.ssgeek.model.LineItem;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

public class JdbcLineItemDao implements LineItemDao {
    private JdbcTemplate jdbcTemplate;

    public JdbcLineItemDao(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }
    //The LineItemDao interface provides methods to support viewing the details of a sales order.


    @Override
    public List<LineItem> getLineItemsBySaleId(int saleId) {
        List<LineItem> lineItemList = new ArrayList<>();
        SqlRowSet results = jdbcTemplate.queryForRowSet("SELECT * FROM lineItem "+
                "WHERE sale_id =? " + "ORDER BY line_item_id");
        while (results.next()){
            lineItemList.add(mapRowToLineItem(results));
        }
        return lineItemList;
    }

    private LineItem mapRowToLineItem(SqlRowSet rowSet){
        LineItem lineItem = new LineItem();
        lineItem.setLineItemId(rowSet.getInt("line_item_id"));
        lineItem.setSaleId(rowSet.getInt("sale_id"));
        lineItem.setProductId(rowSet.getInt("product_id"));
        lineItem.setQuantity(rowSet.getInt("quantity"));
        return lineItem;
    }
}


