package PPersistencia;
import java.io.*;
import java.util.Scanner;
public class Archivo {
   private String nomA;
    //aqui es la asignacion de la ruta de archivo
    public Archivo(String nomA) {
        this.nomA = nomA;
    }
    //creacion fisica del archivo 
    public void Crear() throws IOException
    {
        File archivofisico=new File(nomA);
        try
        {
            if(!archivofisico.exists())
            {
                ObjectOutputStream archi=new ObjectOutputStream(new FileOutputStream(nomA));
                archi.close();
                System.out.println("Archivo creado");
                
            }
            else
            {
                System.out.println("El archivo ya existe en tu computadora");
            }
        }
        catch(IOException e)
        {
            System.out.println("Error al crear el archivo");
        }
    }
    public void Adicionar() throws IOException,FileNotFoundException
    {
        ObjectOutputStream archi=null;
        Scanner sc=new Scanner(System.in);
        String resp;
        try
        {
            if(new File(nomA).exists())
            {
                archi=new AddObjectOutputStream(new FileOutputStream(nomA,true));
                do
                {
                    Persona px=new Persona();
                    px.Leer();
                    archi.writeObject(px);
                    System.out.println("Desea ingresar mas personas? s/n");
                    resp=sc.next(); //s-> si n->no
                }while(resp.equals("s"));
            }
            else
            {
                System.out.println("Crear archivo primero");
            }
        }
        catch(Exception e)
        {
            System.out.println("Error del archivo "+e.getMessage());
        }
        finally
        {
            archi.close();
        }
    }
    public void listar() throws IOException,ClassNotFoundException
    {
        ObjectInputStream archi=null;
        try {
            archi=new ObjectInputStream(new FileInputStream(nomA));
            while(true)
            {
                Persona px=(Persona) archi.readObject();
                px.Mostrar();
            }
            //EOFException
            //Exception -> IOException -> EOFException
            
        } catch (IOException e) {
            System.out.println("Fin del listado");
            
        }catch (ClassNotFoundException e)
        {
            System.out.println("Error: "+e.getMessage());
        }
        finally {
            archi.close();
        }
    }
    
}
