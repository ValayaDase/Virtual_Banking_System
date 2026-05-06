import javax.swing.*;
import java.awt.*;
import java.sql.*;

class Elogin extends JFrame {
    Elogin() {
        Font f = new Font("Futura", Font.BOLD, 40);
        Font f2 = new Font("Calibri", Font.PLAIN, 22);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("photos/login.png"));
        JLabel image = new JLabel(i1);
        image.setBounds(750,80,400,500);

        JPanel login = new JPanel();
        login.setBounds(50,50,600,600);
        login.setLayout(null);
        login.setBackground(Color.WHITE);
        login.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));

        JLabel title = new JLabel("Login", JLabel.CENTER);
        JLabel l1 = new JLabel("Enter Username");
        JTextField t1 = new JTextField(10);
        JLabel l2 = new JLabel("Enter Password");
        JPasswordField t2 = new JPasswordField(10);
        JButton b1 = new JButton("Submit");
        JButton b2 = new JButton("Back");

        title.setFont(f);
        l1.setFont(f2);
        t1.setFont(f2);
        l2.setFont(f2);
        t2.setFont(f2);
        b1.setFont(f2);
        b2.setFont(f2);

        Container c = getContentPane();
        c.setLayout(null);

        title.setBounds(150, 30, 300, 50);
        l1.setBounds(150, 150, 300, 30);
        t1.setBounds(150, 200, 300, 30);
        l2.setBounds(150, 250, 300, 30);
        t2.setBounds(150, 300, 300, 30);
        b1.setBounds(200, 350, 200, 40);
        b2.setBounds(200, 400, 200, 40);

        login.add(title);
        login.add(l1);
        login.add(t1);
        login.add(l2);
        login.add(t2);
        login.add(b1);
        login.add(b2);

        c.add(login);
        c.add(image);
        c.setBackground(Color.WHITE);

        b1.addActionListener(
                a->
                {
                    String url="jdbc:mysql://localhost:3306/batch2";
                    try(Connection con = DriverManager.getConnection(url,"root","Sid@53da$e"))
                    {
                        String sql = "select * from users where username=? and password=?";
                        try(PreparedStatement pst = con.prepareStatement(sql))
                        {
                            pst.setString(1,t1.getText());
                            String s1= new String(t2.getPassword());
                            pst.setString(2,s1);

                            ResultSet rs = pst.executeQuery();

                            if(rs.next())
                            {
                                JOptionPane.showMessageDialog(null,"successfull");
                                new Home(t1.getText());
                                dispose();
                            }
                            else
                            {
                                JOptionPane.showMessageDialog(null,"user does not exist");
                            }
                        }
                    }
                    catch(Exception e)
                    {
                        JOptionPane.showMessageDialog(null,e.getMessage());
                    }
                }
        );



        setVisible(true);
        setSize(2000,850);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("Login");
    }

    public static void main(String[] args) {
        new Elogin();
    }
}
