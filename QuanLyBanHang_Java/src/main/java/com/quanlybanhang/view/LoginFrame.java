package com.quanlybanhang.view;

import com.quanlybanhang.dao.AuthDAO;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private final JTextField user=new JTextField("admin",18);
    private final JPasswordField pass=new JPasswordField("admin123",18);
    public LoginFrame(){
        setTitle("Đăng nhập - Quản lý bán hàng");setDefaultCloseOperation(EXIT_ON_CLOSE);setSize(380,250);setLocationRelativeTo(null);
        JPanel panel=new JPanel(new GridBagLayout());panel.setBorder(BorderFactory.createEmptyBorder(20,25,20,25));
        GridBagConstraints g=new GridBagConstraints();g.insets=new Insets(7,5,7,5);g.fill=GridBagConstraints.HORIZONTAL;
        g.gridx=0;g.gridy=0;panel.add(new JLabel("Tên đăng nhập:"),g);g.gridx=1;panel.add(user,g);
        g.gridx=0;g.gridy=1;panel.add(new JLabel("Mật khẩu:"),g);g.gridx=1;panel.add(pass,g);
        JButton login=new JButton("Đăng nhập");g.gridx=0;g.gridy=2;g.gridwidth=2;panel.add(login,g);
        login.addActionListener(e->doLogin());pass.addActionListener(e->doLogin());add(panel);
    }
    private void doLogin(){
        try{
            String role=new AuthDAO().login(user.getText().trim(),new String(pass.getPassword()));
            if(role==null){JOptionPane.showMessageDialog(this,"Sai tên đăng nhập hoặc mật khẩu.");return;}
            new MainFrame(user.getText().trim(),role).setVisible(true);dispose();
        }catch(Exception ex){JOptionPane.showMessageDialog(this,"Không kết nối được CSDL. Kiểm tra MySQL và mật khẩu.\n"+ex.getMessage());}
    }
}
