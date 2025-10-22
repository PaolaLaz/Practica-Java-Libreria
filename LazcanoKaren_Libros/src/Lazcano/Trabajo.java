package Lazcano;

public class Trabajo {
    
         public int Agregar(int in, Entidad [] arr, Entidad nue){
          if(in < arr.length){
                      arr [in] = nue;
                     in = in +1;
                     return in;
                             
                 }
                 else{
                     System.out.println("Arreglo lleno");
                 
                 }
          return -1;
     }

    public int BuscarProductoXID(Entidad [] arr, String idb, int in){
         
         int cont = 0;
         
         for(cont =0; cont < in; cont++){
                if(idb.equals(arr[cont].getId())){
                      return cont;
                }
         }
         
         return -1;
     }

   
     
     public  int Actualizar(Entidad [] ref,  int ind, Entidad act){
       
       int pos = this.BuscarProductoXID(ref, act.getId(), ind);
        if(pos == -1){
             return -1;       
        }else{
            ref[pos] = act;
            
            return 0;
        }      
    }   

     public int Eliminar(Entidad [] arr, int ind, Entidad act){        
        int pos = this.BuscarProductoXID(arr, act.getId(), ind);

        if (pos == 1) {
            return -1;
        } else {

            for (int cont = pos; cont < ind; cont++) {

                if (cont + 1 == arr.length) {
                    arr[cont] = null;
                } else {
                    arr[cont] = arr[cont + 1];
                }
            }
            return ind - 1;

        }
    } 
}
