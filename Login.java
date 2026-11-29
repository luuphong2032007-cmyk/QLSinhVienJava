package qlsv;
import javax.swing.*;import java.awt.*;import java.sql.*;
public class Login extends JFrame {
 JTextField user=new JTextField("admin",18); JPasswordField pass=new JPasswordField("123",18);
 public Login(){setTitle("Đăng nhập - Quản lý sinh viên");setDefaultCloseOperation(EXIT_ON_CLOSE);setSize(420,260);setLocationRelativeTo(null);setResizable(false);
 JPanel p=new JPanel(new GridBagLayout());p.setBorder(BorderFactory.createEmptyBorder(25,30,25,30));p.setBackground(new Color(240,245,250));GridBagConstraints c=new GridBagConstraints();c.insets=new Insets(8,8,8,8);c.fill=GridBagConstraints.HORIZONTAL;
 JLabel title=new JLabel("QUẢN LÝ SINH VIÊN",SwingConstants.CENTER);title.setFont(new Font("Arial",Font.BOLD,20));c.gridx=0;c.gridy=0;c.gridwidth=2;p.add(title,c);c.gridwidth=1;
 c.gridx=0;c.gridy=1;p.add(new JLabel("Tài khoản:"),c);c.gridx=1;p.add(user,c);c.gridx=0;c.gridy=2;p.add(new JLabel("Mật khẩu:"),c);c.gridx=1;p.add(pass,c);
 JButton b=new JButton("Đăng nhập");c.gridx=0;c.gridy=3;c.gridwidth=2;p.add(b,c);b.addActionListener(e->login());pass.addActionListener(e->login());add(p);}
 void login(){try(Connection cn=DB.get();PreparedStatement ps=cn.prepareStatement("SELECT 1 FROM TaiKhoan WHERE TenDangNhap=? AND MatKhau=?")){ps.setString(1,user.getText().trim());ps.setString(2,new String(pass.getPassword()));try(ResultSet rs=ps.executeQuery()){if(rs.next()){dispose();new Home().setVisible(true);}else JOptionPane.showMessageDialog(this,"Sai tài khoản hoặc mật khẩu");}}catch(Exception ex){JOptionPane.showMessageDialog(this,ex.getMessage());}}
}
