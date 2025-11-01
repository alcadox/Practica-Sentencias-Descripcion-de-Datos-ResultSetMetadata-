import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:sqlite:C:/db/dataDB/sqlite/empresa.db";

        while (true) {
            System.out.print("Introduce una sentencia SELECT por teclado (o 'exit' para salir): ");
            String consulta = sc.nextLine().trim();

            if (consulta.equalsIgnoreCase("exit")) {
                System.out.println("Saliendo del programa...");
                break;
            }

            try {
                Connection conexion = DriverManager.getConnection(url);
                Statement sentencia = conexion.createStatement();
                ResultSet rs = sentencia.executeQuery(consulta);

                System.out.println("Ejecutando consulta....");

                ResultSetMetaData meta = rs.getMetaData();
                int columnas = meta.getColumnCount();

                // Imprimir encabezado
                for (int i = 1; i <= columnas; i++) {
                    System.out.printf("| %-15s", meta.getColumnName(i));
                }
                System.out.println("|");

                // Separador
                for (int i = 1; i <= columnas; i++) {
                    System.out.print("------------------");
                }
                System.out.println();

                // Imprimir datos
                while (rs.next()) {
                    for (int i = 1; i <= columnas; i++) {
                        String valor = rs.getString(i);
                        if (valor == null) valor = "NULL";
                        System.out.printf("| %-15s", valor);
                    }
                    System.out.println("|");
                }

                // Línea final
                for (int i = 1; i <= columnas; i++) {
                    System.out.print("------------------");
                }
                System.out.println();

                rs.close();
                sentencia.close();
                conexion.close();

            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
