
package sistemadegestaogs.model;


public class Categoria {
   private int idCategoria;
    private String categoria;
    
    public Categoria( int idCategoria, String categoria){
        
        this.idCategoria = idCategoria;
        this.categoria = categoria;
    }
   public int getIdCategoria(){
       return idCategoria;
   }
   public String getCategoria(){
       return categoria;
   }
   public void setIdCategoria(int idCategoria){
       this.idCategoria = idCategoria;
   }
   public void setCategoria(String categoria){
       this.categoria = categoria;
   }
    
}
