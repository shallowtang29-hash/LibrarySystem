package ui;

import model.bookOperation;

import java.sql.*;
import java.util.Scanner;

public class MainClass(){
    static void main(String[] args) throws SQLException, ClassNotFoundException {

        //1.注册驱动
        Class.forName("com.mysql.cj.jdbc.Driver");
        DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());

        //2.获取连接对象
        String url = "jdbc:mysql://localhost:3306/library";
        String user = "root";
        String password = "12345";
        Connection connection = DriverManager.getConnection(url, user, password);

        //3.获取执行SQL语句的对象
        Statement stmt = connection.createStatement();

        //4.编写SQL语句并执行,接受返回的结果集
        String sql = "SELECT* FROM library";
        ResultSet rs = stmt.executeQuery(sql);

        //5.处理结果，遍历rs
        while(rs.next()){
            System.out.println(rs.getString(1));
            System.out.println(rs.getString(2));
        }

        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("\n╔════════════════════════════╗");
            System.out.println("║     图书管理系统 V5.2      ║");
            System.out.println("╠════════════════════════════╣");
            System.out.println("║  1. 添加图书                ║");
            System.out.println("║  2. 删除图书                ║");
            System.out.println("║  3. 修改图书                ║");
            System.out.println("║  4. 查询图书                ║");
            System.out.println("║  5. 显示全部                ║");
            System.out.println("║  0. 退出系统                ║");
            System.out.println("╚════════════════════════════╝");
            System.out.print("请选择：");

            int choice = input.nextInt();
            input.nextLine();  // 吃掉换行

            switch (choice) {
                case 1: op.addBook(); break;
                case 2: op.deleteBook(); break;
                case 3: op.changeBook(); break;
                case 4: op.searchBook(); break;
                case 5:
                    op.getAllBooks().forEach(System.out::println);
                    break;
                case 0:
                    System.out.println("再见！");
                    return;
                default:
                    System.out.println("无效选择");
            }
        }
    }
}