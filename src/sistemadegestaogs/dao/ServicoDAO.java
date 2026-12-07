
package sistemadegestaogs.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import sistemadegestaogs.model.Servico;
import sistemadegestaogs.model.Origem;
import sistemadegestaogs.model.Categoria;

public class ServicoDAO {
    
    public List<Servico> listarTodos() throws SQLException {
        List<Servico> lista = new ArrayList<>();
        
        String sql = " SELECT s.id_servico, s.solicitante, s.data_servico, s.observacoes, " +
                           " s.id_categoria, c.categoria AS nome_categoria, s.id_origem, o.origem  AS nome_origem " +
                      " FROM servico s " +
                      " INNER JOIN categoria c ON s.id_categoria = c.id_categoria " +
                      " INNER JOIN origem o ON s.id_origem = o.id_origem ";
        
        try(Connection conn = ConexaoDAO.getConexao();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                
            sistemadegestaogs.model.Servico servico = new sistemadegestaogs.model.Servico();
            
            servico.setIdServico(rs.getInt("id_servico"));
            servico.setSolicitante(rs.getString("solicitante"));
            
            sistemadegestaogs.model.Categoria cat = new sistemadegestaogs.model.Categoria(
            rs.getInt("id_categoria"),
            rs.getString("nome_categoria"));
            
            servico.setCategoria(cat);
            
            sistemadegestaogs.model.Origem orig = new sistemadegestaogs.model.Origem(
            rs.getInt("id_origem"),
            rs.getString("nome_origem"));
            
            servico.setOrigem(orig);
            
            String dataBanco = rs.getString("data_servico");
            
            if(dataBanco != null && !dataBanco.trim().isEmpty()){
            try{
                servico.setDataServico(java.time.LocalDate.parse(dataBanco.trim()));
         }catch(Exception e){
          java.time.format.DateTimeFormatter fmt = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
          servico.setDataServico(java.time.LocalDate.parse(dataBanco.trim(), fmt));
         }
            }
            servico.setObservacoes(rs.getString("observacoes"));
            
            lista.add(servico);
               
            }
        } catch(SQLException ex){
            System.err.println("[ERRO CRÍTICO NO BANCO]: Falha ao executar SELECT em servico. Detalhes: " + ex.getMessage());
            throw ex;
        }
        return lista;
    }


    public void salvar(Servico servico) throws SQLException {
        
        int idUsuarioValido = 4;
        String sqlBuscaUsuario = "SELECT id_usuario FROM usuario LIMIT 1";
        
        try(Connection conn = ConexaoDAO.getConexao();
                PreparedStatement stmtBusca = conn.prepareStatement(sqlBuscaUsuario);
                ResultSet rsBusca = stmtBusca.executeQuery()) {
            
            if(rsBusca.next()){
               idUsuarioValido = rsBusca.getInt("id_usuario");
               System.out.println("[INFO] ID do usuário localizado dinamicamente para o INSERT: " + idUsuarioValido);
            }
        }
        String sql = " INSERT INTO servico(id_usuario, id_origem, id_categoria, solicitante, data_servico, observacoes) " +
                           " VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = ConexaoDAO.getConexao();
                PreparedStatement stmt = conn.prepareStatement(sql)){
            
            int idUsuario = (servico.getUsuario() != null && servico.getUsuario().getIdUsuario() > 0)
                                        ? servico.getUsuario().getIdUsuario()
                    : buscarIdUsuarioPadrao(conn);
            
            stmt.setInt(1, idUsuario);
            stmt.setInt(2, servico.getOrigem().getIdOrigem());
            stmt.setInt(3, servico.getCategoria().getIdCategoria());
            stmt.setString(4, servico.getSolicitante());
            stmt.setDate(5, java.sql.Date.valueOf(servico.getDataServico()));
            stmt.setString(6, servico.getObservacoes());
            
            stmt.executeUpdate();
            System.out.println("[SUCESSO] Nova ordem de Serviço gravada com sucesso no banco dados");
        
        }catch (SQLException ex){
            System.err.println("[ERRO CRITICO NO BANCO] Falha ao executar INSERT em servico. Detalhes: " + ex.getMessage());
            throw ex;
        }
        
      }
    private int buscarIdUsuarioPadrao(Connection conn) throws SQLException{
            String sql = "SELECT id_usuario FROM usuario LIMIT 1";
            try(PreparedStatement stmt = conn.prepareStatement(sql);
                    ResultSet rs = stmt.executeQuery()){
                if(rs.next()){
                    return rs.getInt("id_usuario");
    }
            }
            throw new SQLException("Nenhum usuário encontrado no banco de dados para registrar o serviço");
    }
}


            
        
  
    

