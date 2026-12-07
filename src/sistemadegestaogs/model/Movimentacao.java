
package sistemadegestaogs.model;
import sistemadegestaogs.model.Estoque;
import java.time.LocalDate;

public class Movimentacao {
    
   private int idMovimentacao;
   private Estoque estoque;
    private Servico servico;
    private int quantidade;
   private LocalDate  dataMovimentacao;
  private   String registroAlteracao;
   
public Movimentacao(int idMovimentacao, Estoque estoque, Servico servico, int quantidade, LocalDate dataMovimentacao, String registroAlteracao){
    
    this.idMovimentacao = idMovimentacao;
    this.estoque = estoque;
    this.servico = servico;
    this.quantidade = quantidade;
    this.dataMovimentacao = dataMovimentacao;
    this.registroAlteracao = registroAlteracao;
}
public int getIdMovimentacao(){
    return idMovimentacao;
}
public Estoque getEstoque(){
    return estoque;
}
public Servico getServico(){
    return servico;
}
public int getQuantidade(){
    return quantidade;
}
public LocalDate getDataMovimentacao(){
    return dataMovimentacao;
}
public String getRegistroAlteracao(){
    return registroAlteracao;
}
public void setIdMovimentacao(int idMovimentacao){
    this.idMovimentacao = idMovimentacao;
}
public void setEstoque(Estoque estoque){
    this.estoque = estoque;
}
public void setServico(Servico servico){
    this.servico = servico;
}
public void setQuantidade(int quantidade){
    this.quantidade = quantidade;
}
public void setDataMovimentacao(LocalDate dataMovimentacao){
    this.dataMovimentacao = dataMovimentacao;
}
public void setRegistroAlteracao(String registroAlteracao){
    this.registroAlteracao = registroAlteracao;
}
        
    
}
