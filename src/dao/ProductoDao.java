package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import java.util.ArrayList;
import conexion.Conexion;
import modelo.Productos;

public class ProductoDao {

    public void agregar(Productos p) {
        String sql = "INSERT INTO productos(nombre, precio) VALUES (?, ?)";

        try (Connection cn = Conexion.getConectar(); PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setBigDecimal(2, p.getPrecio());

            ps.executeUpdate();
            System.out.println("Producto agregado");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public List<Productos> listar() {
        List<Productos> lista = new ArrayList<>();
        String sql = "SELECT * FROM productos";

        try (Connection cn = Conexion.getConectar(); PreparedStatement ps = cn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Productos p = new Productos();
                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setPrecio(rs.getBigDecimal("precio"));

                lista.add(p);
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        return lista;
    }

    public int crearPedido(int usuarioId) {
        String sql = "INSERT INTO pedidos(usuario_id, fecha) VALUES (?, CURDATE())";

        try (Connection cn = Conexion.getConectar(); PreparedStatement ps = cn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, usuarioId);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1); // ID del pedido
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        return 0;
    }

    public void agregarDetalle(int pedidoId, int productoId, int cantidad) {

        String sql = """
        INSERT INTO detalle_pedido
        (pedido_id, producto_id, cantidad)
        VALUES (?, ?, ?)
    """;

        try (Connection cn = Conexion.getConectar(); PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, pedidoId);
            ps.setInt(2, productoId);
            ps.setInt(3, cantidad);

            ps.executeUpdate();

            System.out.println("Detalle agregado");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

    }

    public void actualizar(Productos p) {

        String sql = "UPDATE productos SET nombre=?, precio=? WHERE id=?";

        try (Connection cn = Conexion.getConectar(); PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setBigDecimal(2, p.getPrecio());
            ps.setInt(3, p.getId());

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Producto actualizado");
            } else {
                System.out.println("No existe un producto con ese ID");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void eliminar(int id) {

        String sql = "DELETE FROM productos WHERE id=?";

        try (Connection cn = Conexion.getConectar(); PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Producto eliminado");
            } else {
                System.out.println("No existe un producto con ese ID");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
