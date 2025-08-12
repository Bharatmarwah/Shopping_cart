import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;


public class Main {
    public static void main(String[] args)  {
        String item;
        double prize;
        int quantity;
        char currency='₹';

        Scanner sc = input.mysc();//(static method---class.method


        System.out.println("What item would you like to buy?:");
        item=sc.nextLine();
        if (item.isEmpty()) {
            System.out.println("INVALID!!");
            return;
        }


        System.out.println("What is the prize of each?:");
        prize=sc.nextDouble();

        System.out.println("How many would you like?:");
        quantity=sc.nextInt();

        double amount=prize*quantity;

        String border = "+------------------------------------------------+";
        String title  = "|               BILL DETAILS                     |";
        String itemLine = String.format("| ITEMS: %-40s|",quantity + " " + item);
        String amountLine = String.format("| TOTAL AMOUNT: %-33s|",currency+""+amount);

        System.out.println(border);
        System.out.println(title);
        System.out.println(border);
        System.out.println(itemLine);
        System.out.println(amountLine);
        System.out.println(border);


      Connection con2 =  database.getConnection();



        String query="INSERT INTO info VALUE(?,?,?,?)";
        try {
            PreparedStatement ps = con2.prepareStatement(query);
            ps.setString(1,item);
            ps.setDouble(2,prize);
            ps.setInt(3,quantity);
            ps.setDouble(4,amount);

            int rs = ps.executeUpdate();
/* JUST TO CHECK THE DATABASE INSERTION---
            if(rs>0){
                System.out.println("success");
            }
            else{
                System.out.println("failed");
            }
*/


        } catch (SQLException e) {
            e.printStackTrace();
        }


    }
}