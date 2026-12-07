
package sistemadegestaogs.model;


public class Origem {
  private int   idOrigem;
   private String  origem;
   
   public Origem( int idOrigem, String origem){
       
       this.idOrigem = idOrigem;
       this.origem = origem;
   }
   public int getIdOrigem(){
       return idOrigem;
   }
   public String getOrigem(){
       return origem;
   }
   public void setIdOrigem(int idOrigem){
       this.idOrigem = idOrigem;
   }
   public void setOrigem(String origem){
       this.origem = origem;
   }
   
    
}
