
package sistemadegestaogs.model;

public class Estoque {
 private int idEstoque;
 private String  equipamento;
 private String   modelo;
 private String  codigoBarras;
 private int  quantidadeAtual;
 private int    alertaMinimo;
 
 public Estoque( int idEStoque, String equipamento, String modelo, String codigoBarras, int quantidadeAtual, int alertaMinimo){
     this.idEstoque = idEstoque;
     this.equipamento = equipamento;
     this.modelo = modelo;
     this.codigoBarras = codigoBarras;
     this.quantidadeAtual = quantidadeAtual;
     this.alertaMinimo = alertaMinimo;
 }
 public int getIdEstoque(){
     return idEstoque;
 }
 public String getEquipamento(){
     return equipamento;
 }
 public String getModelo(){
     return modelo;
 }
 public String getCodigoBarras(){
     return codigoBarras;
 }
 public int getQuantidadeAtual(){
     return quantidadeAtual;
 }
 public int getAlertaMinimo(){
     return alertaMinimo;
 }
 public void setIdEStoque(int idEstoque){
     this.idEstoque= idEstoque;
 }
 public void setEquipamento(String equipamento){
     this.equipamento = equipamento;
 }
 public void setModelo(String modelo){
     this.modelo = modelo;
 }
 public void setCodigoBarras(String codigoBarras){
     this.codigoBarras = codigoBarras;
 }
 public void setQuantidadeAtual(int quantidadeAtual){
     this.quantidadeAtual = quantidadeAtual;
 }
 public void setalertaMinimo(int alertaMinimo){
     this.alertaMinimo = alertaMinimo;
 }
    
}
