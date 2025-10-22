package Lazcano;

import java.io.*;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Archivo {
    
    public void ArregloAAcrhivo(Entidad [] arr, int i, String nomArchivo){
        
        FileWriter fw;
        PrintWriter pluma;
        
        
        try {
            fw = new FileWriter(nomArchivo);
            pluma = new PrintWriter(fw);
            
            for(int c=0; c<i;c++){
                String dis = "Libre";
                if(arr[c].getDisponibilidad().equals(dis))
                    pluma.println(arr[c].getId() + "/" + arr[c].getNombre() + /*"/" +arr[c].getDescripcion()+ "/" + arr[c].getCosto()+ */"/" + arr[c].getAño()+ "/" + arr[c].getAutor()+"/" + arr[c].getDisponibilidad());
            }
            
          
            
            pluma.flush();
            pluma.close();
            fw.close();
            
        } catch (IOException ex) {
            
            System.out.println("Error: " + ex.getMessage());
            
             }       
    }
    
    
    public int ArchivoAArreglo(String nomArchivo,Entidad [] ref,int i) {
        
        File archivo = null;
        FileReader fr = null;
        BufferedReader br = null;
        
         // Apertura del fichero y creacion de BufferedReader para poder
         // hacer una lectura comoda (disponer del metodo readLine()).
             
        try {
            archivo = new File (nomArchivo);
            fr = new FileReader (archivo);
            br = new BufferedReader(fr);
            
            String linea;
            
            while((linea=br.readLine())!=null){
                Entidad temp = new Entidad();
                 
                String [] apunta = linea.split(";");
                temp.setId(apunta[0]);
                temp.setNombre(apunta[1]);   
                //temp.setDescripcion(apunta[2]);
                //temp.setCosto(Integer.parseInt(apunta[]));
                temp.setAño(Integer.parseInt(apunta[2]));
                temp.setAutor(apunta[3]);
                temp.setDisponibilidad(apunta[4]);
                
                
                Trabajo t = new Trabajo();
                i=t.Agregar(i, ref, temp);
                
            }
      
        } catch (FileNotFoundException ex) {
           System.out.println("Error: " + ex.getMessage());
        } catch (IOException ex) {
            Logger.getLogger(Archivo.class.getName()).log(Level.SEVERE, null, ex);
        }
  
         return i;
    }    

}
