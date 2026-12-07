
package sistemadegestaogs.model;

public class Desempenho {
private int idDesempenho;
private double tempoCarregamento;
private String rotaPagina;
private String metodo;
private String dataAcesso;

public Desempenho( int idDesempenho, double tempoCarregamento, String rotaPagina, String metodo, String dataAcesso){
    this.idDesempenho = idDesempenho;
    this.tempoCarregamento = tempoCarregamento;
    this.rotaPagina = rotaPagina;
    this.metodo = metodo;
    this.dataAcesso = dataAcesso;
}
public int getIdDesempenho(){
    return idDesempenho;
}
public double getTempoCarregamento(){
    return tempoCarregamento;
}
public String getRotaPagina(){
    return rotaPagina;
}
public String getMetodo(){
    return metodo;
}
public String getDataAcesso(){
    return dataAcesso;
}
public void setIdDesempenho( int idDesempenho){
    this.idDesempenho = idDesempenho;
}
public void setTempoCarregamento(double tempoCarregamento){
    this.tempoCarregamento = tempoCarregamento;
}
public void setRotaPagina(String rotaPagina){
    this.rotaPagina = rotaPagina;
}
public void setMetodo(String metodo){
    this.metodo = metodo;
}
public void setDataAcesso(String dataAcesso){
    this.dataAcesso = dataAcesso;
}
}
