
package sistemadegestaogs.model;

import sistemadegestaogs.model.Origem;
import sistemadegestaogs.model.Categoria;
import java.time.LocalDate;

public class Servico {
 private int  idServico;
 private Usuario usuario;
 private Origem origem;
 private Categoria categoria;
 private String solicitante;
 private LocalDate dataServico;
 private String observacoes;
 
 public Servico(){
     
 }
 public Servico(int idServico, Usuario usuario, Origem origem, Categoria categoria, String solicitante, LocalDate dataServico, String observacoes){
        
        this.idServico = idServico;
        this.usuario = usuario;
        this.origem = origem;
        this.categoria = categoria;
        this.solicitante = solicitante;
        this.dataServico = dataServico;
        this.observacoes = observacoes;
    }
    public int  getIdServico(){
        return idServico;
    }
    public Usuario getUsuario(){
        return usuario;
    }
    public Origem getOrigem(){
        return origem;
    }
    public Categoria getCategoria(){
        return categoria;
    }
    public String getSolicitante(){
        return solicitante;
    }
    public LocalDate getDataServico(){
        return dataServico;
    }
    public String getObservacoes(){
        return observacoes;
    }
    public void setIdServico( int idServico){
        this.idServico = idServico;
    }
    public void setUsuario (Usuario usuario){
        this.usuario = usuario;
    }
    public void setOrigem(Origem origem){
        this.origem = origem;
    }
    public void setCategoria(Categoria categoria){
        this.categoria = categoria;
    }
    public void setSolicitante( String solicitante){
        this.solicitante = solicitante;
    }
    public void setDataServico(LocalDate dataServico){
        this.dataServico = dataServico;
    }
    public void setObservacoes(String observacoes){
        this.observacoes = observacoes;
    }
}
