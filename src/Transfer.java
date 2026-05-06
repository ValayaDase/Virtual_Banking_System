import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

class Transfer extends JFrame {
    Transfer(String username) {
        Font f = new Font("Futura", Font.BOLD, 30);
        Font f2 = new Font("Calibri", Font.PLAIN, 18);

        JPanel transfer = new JPanel();
        transfer.setLayout(null);
        transfer.setBounds(420,100,400,500);
        transfer.setBackground(Color.WHITE);
        transfer.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));

        JLabel title = new JLabel("Transfer Funds", JLabel.CENTER);
        JLabel l1 = new JLabel("Receiver:");
        JTextField t1 = new JTextField(10);

        JLabel l2 = new JLabel("Amount:");
        JTextField t2 = new JTextField(10);

        JButton b1 = new JButton("Transfer");
        JButton b2 = new JButton("Back");

        title.setFont(f);
        l1.setFont(f2);
        t1.setFont(f2);
        l2.setFont(f2);
        t2.setFont(f2);
        b1.setFont(f2);
        b2.setFont(f2);



        int labelX = 50, fieldX = 200, yStart = 100, width = 150, height = 30, gap = 80;

        title.setBounds(50, 20, 300, 40);

        l1.setBounds(labelX, yStart, width, height);
        t1.setBounds(fieldX, yStart, width, height);

        l2.setBounds(labelX, yStart + gap, width, height);
        t2.setBounds(fieldX, yStart + gap, width, height);

        b1.setBounds(50, yStart + 2 * gap, 120, 40);
        b2.setBounds(200, yStart + 2 * gap, 120, 40);

        transfer.add(title);
        transfer.add(l1);
        transfer.add(t1);
        transfer.add(l2);
        transfer.add(t2);
        transfer.add(b1);
        transfer.add(b2);


        Container c = getContentPane();
        c.setLayout(null);
        c.add(transfer);
        c.setBackground(Color.WHITE);

        b2.addActionListener(
                a->
                {
                    new Home(username);
                    dispose();
                }
        );

        b1.addActionListener(
                a->
                {
                    String samnewala = t1.getText();
                    String s2 = t2.getText();

                    if(samnewala.isEmpty()||s2.isEmpty())
                    {
                        JOptionPane.showMessageDialog(null,"cannot be empty");
                        return;
                    }

                    //round 1

                    double balance= fetchbalance(username);
                    double amount = Double.parseDouble(s2);
                    if(amount>balance)
                    {
                        JOptionPane.showMessageDialog(null,"Insufficient balance");
                        return;
                    }
                    double total = balance - amount;

                    //round 2

                    updatebalance(username,total);
                    updatepassbook(username,"Transfer to "+samnewala, -amount, balance-amount);


                    //round 3

                    balance = fetchbalance(samnewala);
                    total = amount + balance ;

                    //round 4

                    updatebalance(samnewala,total);
                    JOptionPane.showMessageDialog(null,"successfully transfered");
                    t1.setText("");
                    t2.setText("");
                    updatepassbook(samnewala,"transfered from "+username,amount,balance+amount);

                }
        );

        setVisible(true);
        setSize(2000,850);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("Transfer Funds");
    }


    double fetchbalance(String username)
    {
        double balance = 0.0;
        String url="jdbc:mysql://localhost:3306/batch2";
        try(Connection con = DriverManager.getConnection(url,"root","Sid@53da$e"))
        {
            String sql = "select balance from users where username = ?";
            try(PreparedStatement pst = con.prepareStatement(sql))
            {
                pst.setString(1,username);

                ResultSet rs = pst.executeQuery();
                if(rs.next())
                {
                    balance = rs.getDouble("balance");
                }

            }
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null,e.getMessage());
        }
        return balance;
    }


    void updatebalance(String username, double total)
    {
        String url="jdbc:mysql://localhost:3306/batch2";
        try(Connection con = DriverManager.getConnection(url,"root","Sid@53da$e"))
        {
            String sql = "update users set balance=? where username=?";
            try(PreparedStatement pst = con.prepareStatement(sql))
            {
                pst.setDouble(1,total);
                pst.setString(2,username);
                pst.executeUpdate();

            }
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null,e.getMessage());
        }
    }

    void updatepassbook(String username, String desc, double amount, double total)
    {
        String url="jdbc:mysql://localhost:3306/batch2";
        try(Connection con = DriverManager.getConnection(url,"root","Sid@53da$e"))
        {
            String sql = "insert into transactions(username,description,amount,balance) values (?,?,?,?)";
            try(PreparedStatement pst = con.prepareStatement(sql))
            {
                pst.setString(1,username);
                pst.setString(2,desc);
                pst.setDouble(3,amount);
                pst.setDouble(4,total);

                pst.executeUpdate();
            }
        }
        catch (Exception e)
        {
            JOptionPane.showMessageDialog(null,e.getMessage());
        }
    }

    public static void main(String[] args) {
        new Transfer("ram");
    }
}
