
package sistemadegestaogs.model;


public class Usuario {
   private int idUsuario;
  private String  nome;
  private String  login;
    private String email;
   private String  senha;
   private String nivelAcesso;
 private int status;
 
 public Usuario( int idUsuario, String nome, String login, String email, String senha, String nivelAcesso, int status){
     
     this.idUsuario = idUsuario;
     this.nome = nome;
     this.login = login;
     this. email = email;
     this. senha = senha;
     this.nivelAcesso = nivelAcesso;
     this.status = status;
 }
 public int getIdUsuario(){
     return idUsuario;
 }
 public String getNome(){
     return nome;
 }
 public String getLogin(){
     return login;
 }
 public String getEmail(){
     return email;
 }
 public String getSenha(){
     return senha;
 }
 public String getNivelAcesso(){
     return nivelAcesso;
 }
 public int getStatus(){
     return status;
 }
 public void setIdUsuario(int idUsuario){
     this.idUsuario = idUsuario;
 }
 public void setNome(String nome){
     this.nome = nome;
 }
 public void setLogin(String login){
     this.login = login;
 }
 public void setEmail(String email){
     this.email = email;
 }
 public void setSenha( String senha){
     this. senha = senha;
 }
 public void setNivelAcesso(String nivelAcesso){
     this.nivelAcesso = nivelAcesso;
 }
 public void setStatus(int status){
     this.status = status;
     }
}
