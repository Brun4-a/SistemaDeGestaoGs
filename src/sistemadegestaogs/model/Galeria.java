
package sistemadegestaogs.model;
import java.time.LocalDate;

public class Galeria {
private int  idGaleria;
private Servico  servico;
private String titulo;
private String observacao;
private String   caminhoFoto;
private LocalDate dataPostagem;

public Galeria( int idGaleria, Servico servico, String titulo, String observacao, String caminhoFoto, LocalDate dataPostagem){
    this.idGaleria = idGaleria;
    this.servico = servico;
    this.titulo = titulo;
    this.observacao = observacao;
    this.caminhoFoto = caminhoFoto;
    this.dataPostagem = dataPostagem;
}
public int getIdGaleria(){
    return idGaleria;
}
public Servico getServico(){
    return servico;
}
public String getTitulo(){
    return titulo;
}
public String getObservacao(){
    return observacao;
}
public String getCaminhoFoto(){
    return caminhoFoto;
}
public LocalDate getDataPostagem(){
    return dataPostagem;
}
public void setIdGaleria(int idGaleria){
    this.idGaleria = idGaleria;
}
public void setServico(Servico servico){
    this.servico = servico;
}
public void setTitulo(String titulo){
    this.titulo = titulo;
}
public void setObservacao(String observacao){
    this.observacao = observacao;
}
public void setCaminhoFoto(String caminhoFoto){
    this.caminhoFoto = caminhoFoto;
}
public void setDataPostagem(LocalDate dataPostagem){
    this.dataPostagem = dataPostagem;
}
    
}
