package clasesobjetos.bloqueStatic;

public class ConfigurationDB {
    static String URL;
    static String User;

    static {
        URL = "jdbc:mysql://localhost:3306/clasesobjetos";
        User = "root";
        System.out.println("Conectado com o Banco de Dados");
    }

    P
}
