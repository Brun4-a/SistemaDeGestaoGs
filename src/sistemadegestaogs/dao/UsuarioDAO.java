
package sistemadegestaogs.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class UsuarioDAO {
    
    public boolean autenticarUsuario(String loginDigitado, String senhaDigitada) throws SQLException{
        
    String sql = "SELECT login, senha FROM usuario";
    
    try(Connection conn = ConexaoDAO.getConexao();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()) {
        
        while(rs.next()){
            String loginBanco = rs.getString("login");
            String senhaBanco = rs.getString("senha");
            
            if(loginBanco !=null && senhaBanco !=null) {
              
                String logLimpoBanco = loginBanco.trim();
                String senLimpoBanco = senhaBanco.trim();
                
                String logLimpoTela = loginDigitado.trim();
                String senLimpoTela = senhaDigitada.trim();
                
                if(logLimpoBanco.equalsIgnoreCase(logLimpoTela) && senLimpoBanco.equals(senLimpoTela)){
                    System.out.println("[SUCESSO INTERNO] Autenticação validada com sucesso em memória!");
                    return true;
                }
            }
        }
    }catch( SQLException ex) {
        System.err.println("[ERRO CRITICO NO DAO] Falha ao ler registros de usuários. Detalhes: " + ex.getMessage());
        throw ex;
    }
    return false;
    }
}
        
     
        
       
    
    
     
    


    

