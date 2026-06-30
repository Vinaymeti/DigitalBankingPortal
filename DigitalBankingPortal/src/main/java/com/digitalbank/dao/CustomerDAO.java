package com.digitalbank.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.digitalbank.model.Customer;
import com.digitalbank.util.DBConnection;

public class CustomerDAO {

    public boolean registerCustomer(Customer customer) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO customer(full_name,email,password,phone,account_number,balance,address) VALUES(?,?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, customer.getFullName());
            ps.setString(2, customer.getEmail());
            ps.setString(3, customer.getPassword());
            ps.setString(4, customer.getPhone());
            ps.setLong(5, customer.getAccountNumber());
            ps.setDouble(6, customer.getBalance());
            ps.setString(7, customer.getAddress());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

}