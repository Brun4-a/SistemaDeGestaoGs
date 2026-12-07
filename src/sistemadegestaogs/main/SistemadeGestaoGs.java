
package sistemadegestaogs.main;



public class SistemadeGestaoGs {

    public static void main(String[] args) {
        
      java.awt.EventQueue.invokeLater(new Runnable(){
          @Override
          
          public void run(){
              
              sistemadegestaogs.view.TelaLogin telaLogin = new sistemadegestaogs.view.TelaLogin();
              telaLogin.setVisible(true);
      
          }
      });
   }
    
}
