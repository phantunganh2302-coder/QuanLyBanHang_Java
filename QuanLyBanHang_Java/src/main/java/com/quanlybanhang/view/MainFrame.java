package com.quanlybanhang.view;

import com.quanlybanhang.dao.*;
import com.quanlybanhang.model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.*;

public class MainFrame extends JFrame {
    private final String role;
    private final ProductDAO products=new ProductDAO();
    private final CustomerDAO customers=new CustomerDAO();
    private final SalesDAO sales=new SalesDAO();
    private JTable productTable,customerTable,invoiceTable;
    private DefaultTableModel productModel,customerModel,invoiceModel;
    private JTextField pId=new JTextField(),pName=new JTextField(),pPrice=new JTextField(),pQty=new JTextField(),pCat=new JTextField();
    private JTextField cId=new JTextField(),cName=new JTextField(),cPhone=new JTextField(),cAddress=new JTextField(),cPoints=new JTextField("0");
    private JTextField saleProduct=new JTextField(),saleQty=new JTextField("1"),saleCustomer=new JTextField();
    private final Map<String,Integer> cart=new LinkedHashMap<>();
    private final JTextArea cartArea=new JTextArea(8,35);

    public MainFrame(String username,String role){
        this.role=role;setTitle("QUẢN LÝ BÁN HÀNG - "+username+" ("+role+")");setSize(1050,680);setLocationRelativeTo(null);setDefaultCloseOperation(EXIT_ON_CLOSE);
        JTabbedPane tabs=new JTabbedPane();
        tabs.addTab("Sản phẩm",productPanel());
        tabs.addTab("Khách hàng",customerPanel());
        tabs.addTab("Bán hàng",salesPanel());
        tabs.addTab("Hóa đơn",invoicePanel());
        tabs.addTab("Thống kê",reportPanel());
        if(!role.equals("ADMIN")){tabs.setEnabledAt(0,false);tabs.setEnabledAt(1,false);tabs.setEnabledAt(4,false);}
        add(tabs);refreshAll();
    }
    private JPanel productPanel(){
        JPanel panel=new JPanel(new BorderLayout(8,8));productModel=model("Mã SP","Tên sản phẩm","Đơn giá","Tồn kho","Danh mục");productTable=new JTable(productModel);panel.add(new JScrollPane(productTable),BorderLayout.CENTER);
        JPanel form=new JPanel(new GridLayout(2,5,6,4));
        addField(form,"Mã SP",pId);addField(form,"Tên SP",pName);addField(form,"Đơn giá",pPrice);addField(form,"Số lượng",pQty);addField(form,"Danh mục",pCat);
        JPanel buttons=new JPanel();JButton save=new JButton("Thêm / Cập nhật"),del=new JButton("Xóa"),refresh=new JButton("Làm mới");
        save.addActionListener(e->safe(()->{products.save(new Product(pId.getText().trim(),pName.getText().trim(),Double.parseDouble(pPrice.getText()),Integer.parseInt(pQty.getText()),pCat.getText().trim()));refreshProducts();}));
        del.addActionListener(e->safe(()->{int row=productTable.getSelectedRow();if(row<0)throw new Exception("Chọn sản phẩm cần xóa.");products.delete(productModel.getValueAt(row,0).toString());refreshProducts();}));
        refresh.addActionListener(e->refreshProducts());buttons.add(save);buttons.add(del);buttons.add(refresh);
        JPanel south=new JPanel(new BorderLayout());south.add(form,BorderLayout.CENTER);south.add(buttons,BorderLayout.SOUTH);panel.add(south,BorderLayout.SOUTH);
        productTable.getSelectionModel().addListSelectionListener(e->{if(!e.getValueIsAdjusting()&&productTable.getSelectedRow()>=0){int r=productTable.getSelectedRow();pId.setText(""+productModel.getValueAt(r,0));pName.setText(""+productModel.getValueAt(r,1));pPrice.setText(""+productModel.getValueAt(r,2));pQty.setText(""+productModel.getValueAt(r,3));pCat.setText(""+productModel.getValueAt(r,4));}});
        return panel;
    }
    private JPanel customerPanel(){
        JPanel panel=new JPanel(new BorderLayout(8,8));customerModel=model("Mã KH","Tên khách hàng","Điện thoại","Địa chỉ","Điểm");customerTable=new JTable(customerModel);panel.add(new JScrollPane(customerTable),BorderLayout.CENTER);
        JPanel form=new JPanel(new GridLayout(2,5,6,4));addField(form,"Mã KH",cId);addField(form,"Tên KH",cName);addField(form,"Điện thoại",cPhone);addField(form,"Địa chỉ",cAddress);addField(form,"Điểm",cPoints);
        JPanel buttons=new JPanel();JButton save=new JButton("Thêm / Cập nhật"),del=new JButton("Xóa"),refresh=new JButton("Làm mới");
        save.addActionListener(e->safe(()->{customers.save(new Customer(cId.getText().trim(),cName.getText().trim(),cPhone.getText().trim(),cAddress.getText().trim(),Integer.parseInt(cPoints.getText())));refreshCustomers();}));
        del.addActionListener(e->safe(()->{int r=customerTable.getSelectedRow();if(r<0)throw new Exception("Chọn khách hàng cần xóa.");customers.delete(customerModel.getValueAt(r,0).toString());refreshCustomers();}));
        refresh.addActionListener(e->refreshCustomers());buttons.add(save);buttons.add(del);buttons.add(refresh);
        JPanel south=new JPanel(new BorderLayout());south.add(form);south.add(buttons,BorderLayout.SOUTH);panel.add(south,BorderLayout.SOUTH);
        customerTable.getSelectionModel().addListSelectionListener(e->{if(!e.getValueIsAdjusting()&&customerTable.getSelectedRow()>=0){int r=customerTable.getSelectedRow();cId.setText(""+customerModel.getValueAt(r,0));cName.setText(""+customerModel.getValueAt(r,1));cPhone.setText(""+customerModel.getValueAt(r,2));cAddress.setText(""+customerModel.getValueAt(r,3));cPoints.setText(""+customerModel.getValueAt(r,4));}});
        return panel;
    }
    private JPanel salesPanel(){
        JPanel panel=new JPanel(new BorderLayout(10,10));JPanel top=new JPanel(new GridLayout(2,3,8,6));
        addField(top,"Mã sản phẩm",saleProduct);addField(top,"Số lượng",saleQty);addField(top,"Mã khách hàng (có thể bỏ trống)",saleCustomer);
        JButton add=new JButton("Thêm vào giỏ");add.addActionListener(e->{try{String id=saleProduct.getText().trim();int q=Integer.parseInt(saleQty.getText());if(id.isEmpty()||q<1)throw new Exception("Nhập mã SP và số lượng hợp lệ.");cart.merge(id,q,Integer::sum);updateCart();}catch(Exception ex){error(ex);}});
        JButton clear=new JButton("Xóa giỏ");clear.addActionListener(e->{cart.clear();updateCart();});
        JButton checkout=new JButton("Thanh toán / Tạo hóa đơn");checkout.addActionListener(e->safe(()->{String invoice="HD"+System.currentTimeMillis();sales.checkout(invoice,saleCustomer.getText().trim(),cart);cart.clear();updateCart();refreshAll();JOptionPane.showMessageDialog(this,"Đã tạo hóa đơn: "+invoice);}));
        JPanel actions=new JPanel();actions.add(add);actions.add(clear);actions.add(checkout);
        cartArea.setEditable(false);panel.add(top,BorderLayout.NORTH);panel.add(new JScrollPane(cartArea),BorderLayout.CENTER);panel.add(actions,BorderLayout.SOUTH);return panel;
    }
    private JPanel invoicePanel(){JPanel p=new JPanel(new BorderLayout());invoiceModel=model("Mã hóa đơn","Ngày lập","Khách hàng","Tổng tiền");invoiceTable=new JTable(invoiceModel);p.add(new JScrollPane(invoiceTable));JButton b=new JButton("Làm mới");b.addActionListener(e->refreshInvoices());p.add(b,BorderLayout.SOUTH);return p;}
    private JPanel reportPanel(){JPanel p=new JPanel(new GridBagLayout());JButton b=new JButton("Tính tổng doanh thu");JLabel result=new JLabel("Nhấn nút để xem doanh thu.");b.addActionListener(e->safe(()->result.setText(String.format("Tổng doanh thu: %, .0f VNĐ",sales.revenue()))));p.add(b);p.add(result);return p;}
    private void addField(JPanel p,String label,JTextField field){JPanel x=new JPanel(new BorderLayout(2,2));x.add(new JLabel(label),BorderLayout.NORTH);x.add(field);p.add(x);}
    private DefaultTableModel model(String... cols){return new DefaultTableModel(cols,0){public boolean isCellEditable(int r,int c){return false;}};}
    private void refreshAll(){refreshProducts();refreshCustomers();refreshInvoices();}
    private void refreshProducts(){try{productModel.setRowCount(0);for(Product x:products.all())productModel.addRow(new Object[]{x.getMaSP(),x.getTenSP(),x.getDonGia(),x.getSoLuongTon(),x.getDanhMuc()});}catch(Exception e){error(e);}}
    private void refreshCustomers(){try{customerModel.setRowCount(0);for(Customer x:customers.all())customerModel.addRow(new Object[]{x.getMaKH(),x.getTenKH(),x.getSoDienThoai(),x.getDiaChi(),x.getDiemTichLuy()});}catch(Exception e){error(e);}}
    private void refreshInvoices(){try{invoiceModel.setRowCount(0);for(Object[] x:sales.invoices())invoiceModel.addRow(x);}catch(Exception e){error(e);}}
    private void updateCart(){StringBuilder s=new StringBuilder("GIỎ HÀNG\n");cart.forEach((k,v)->s.append(k).append(" x ").append(v).append("\n"));cartArea.setText(s.toString());}
    private void safe(Throwing action){try{action.run();}catch(Exception e){error(e);}}
    private void error(Exception e){JOptionPane.showMessageDialog(this,e.getMessage(),"Thông báo",JOptionPane.ERROR_MESSAGE);}
    @FunctionalInterface private interface Throwing{void run()throws Exception;}
}
