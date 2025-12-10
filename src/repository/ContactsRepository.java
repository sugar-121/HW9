package repository;

import entity.Contact;
import util.ApplicationContext;

import java.sql.*;

public class ContactsRepository {
    private Connection connection = ApplicationContext.getInstance().getConnection();


    public boolean add(Contact contact) {
        if (fetchByNumber(contact.getNumber()) == -1) {
            try {
                String sql1 = "insert into contacts (name)  values (?) on conflict (name) do nothing";
                PreparedStatement preS1 = connection.prepareStatement(sql1, Statement.RETURN_GENERATED_KEYS);
                preS1.setString(1, contact.getName());
                preS1.executeUpdate();
                ResultSet generatedKeys = preS1.getGeneratedKeys();
                int contactId = -1;
                if (generatedKeys.next()) {
                    contactId = generatedKeys.getInt(1);
                } else {
                    contactId = fetchByName(contact.getName());
                }
                String sql2 = "insert into numbers (contact_id , number) values (? , ?)";
                PreparedStatement preS2 = connection.prepareStatement(sql2);
                preS2.setInt(1, contactId);
                preS2.setString(2, contact.getNumber());
                int rowsInserted = preS2.executeUpdate();
                if (rowsInserted > 0) {
                    System.out.println("Added successfully.");
                }

            } catch (SQLException e) {
                return false;
            }
            return true;
        } else {
            System.out.println("Repeated number!");
            return false;
        }
    }

    public int fetchByNumber(String number) {
        try {
            String sql = "select contact_id from numbers where number = ?";
            PreparedStatement preS = connection.prepareStatement(sql);
            preS.setString(1, number);
            ResultSet resultSet = preS.executeQuery();
            if (resultSet.next()) {
                return resultSet.getInt("contact_id");
            } else {
                return -1;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public int fetchByName(String name) {
        try {
            String sql = "select id from contacts where name = ?";
            PreparedStatement preS = connection.prepareStatement(sql);
            preS.setString(1, name);
            ResultSet resultSet = preS.executeQuery();
            if (resultSet.next()) {
                return resultSet.getInt("id");
            } else {
                return -1;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


}
