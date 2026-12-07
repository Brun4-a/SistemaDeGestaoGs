
package sistemadegestaogs.dao;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;


public class ConexaoDAO {
    
    private static Properties carregarPropriedades() throws SQLException{
        
        Properties props = new Properties();
        try(FileInputStream fis = new FileInputStream("config.properties")){
            props.load(fis);
            return props;
                    
        }catch(IOException e){
            throw new SQLException("Erro crítico: Não foi possível carregar o arquivo de configuração seguro 'config.properties'. " +e.getMessage());
        }
    }
    public static Connection getConexao() throws SQLException {
        try{
            Properties props = carregarPropriedades();
            String url = props.getProperty("db.url");
            String usuario = props.getProperty("db.usuario");
            String senha = props.getProperty("db.senha");
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            Connection conn =  DriverManager.getConnection(url, usuario, senha);
         
            if(conn !=null && conn.isValid(2)){
                System.out.println("[INFO] Canal de comunicação com o MYSQL gs_sat validado e pronto.");
            }
            return conn;
        }catch(ClassNotFoundException e){
            throw new SQLException("O Driver JDBC do MYSQL não foi localizado nas bibliotecas do projeto: " + e.getMessage());
            
        }
    }
    
    }

