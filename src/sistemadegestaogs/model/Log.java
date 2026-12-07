
package sistemadegestaogs.model;


public class Log {
private int idLog;
 private Usuario usuario;
 private String localErro;
 private String tipoAcao;
private int idRegistroAfetado;
private String dataHora;

public Log( int idLog, Usuario usuario, String localErro, String tipoAcao, int idRegistroAfetado, String dataHora){
    this.idLog = idLog;
    this.usuario = usuario;
    this.localErro = localErro;
    this.tipoAcao = tipoAcao;
    this.idRegistroAfetado = idRegistroAfetado;
    this.dataHora = dataHora;
}
public int getIdLog(){
    return idLog;
}
public Usuario getUsuario(){
    return usuario;
}
public String getLocalErro(){
    return localErro;
}
public String tipoAcao(){
    return tipoAcao;
}
public int getIdRegistroAfetado(){
    return idRegistroAfetado;
}
public String getdataHora(){
    return dataHora;
}
public void setIdLog(int idLog){
    this.idLog = idLog;
}
public void setUsuario(Usuario usuario){
    this.usuario = usuario;
}
public void setlocalErro(String localErro){
    this.localErro = localErro;
}
public void settipoAcao(String tipoAcao){
    this.tipoAcao = tipoAcao;
}
public void setIdRegistroAfetado( int idRegistroAfetado){
    this.idRegistroAfetado = idRegistroAfetado;
}
public void setDataHora(String dataHora){
    this.dataHora = dataHora;
}
    
}
