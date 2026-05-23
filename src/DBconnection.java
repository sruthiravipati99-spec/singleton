
 import java.util.List;



public class DBconnection{

          String url;
          String username;
          String password;
           List<Object>connection;

       private static volatile  DBconnection instance = null;


       private DBconnection(){}

      public static DBconnection getInstance() {

               if(instance == null){
                  synchronized(DBconnection.class) {
                      if(instance == null){
                      instance = new DBconnection();
                     }
                  }
              }
          return instance;
      }
}
