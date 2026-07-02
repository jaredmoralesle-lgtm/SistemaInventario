package config;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class LaptopDAO {

    // 📋 LISTAR LAPTOPS
    public static void listar() {
        try {
            Connection con = Conexion.conectar();

            String sql = "SELECT * FROM laptops";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n📋 LISTA DE LAPTOPS:");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("marca") + " | " +
                    rs.getString("modelo") + " | " +
                    rs.getDouble("precio") + " | " +
                    rs.getInt("stock")
                );
            }

        } catch (Exception e) {
            System.out.println("Error al listar laptops ❌");
            e.printStackTrace();
        }
    }

    // ➕ AGREGAR LAPTOP
    public static void agregar() {
        try {
            Scanner sc = new Scanner(System.in);

            System.out.print("Marca: ");
            String marca = sc.nextLine();

            System.out.print("Modelo: ");
            String modelo = sc.nextLine();

            System.out.print("Precio: ");
            double precio = sc.nextDouble();

            System.out.print("Stock: ");
            int stock = sc.nextInt();

            Connection con = Conexion.conectar();

            String sql = "INSERT INTO laptops (marca, modelo, precio, stock) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, marca);
            ps.setString(2, modelo);
            ps.setDouble(3, precio);
            ps.setInt(4, stock);

            ps.executeUpdate();

            System.out.println("✔ Laptop agregada correctamente");

        } catch (Exception e) {
            System.out.println("Error al agregar laptop ❌");
            e.printStackTrace();
        }
    }
}