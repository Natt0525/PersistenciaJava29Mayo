package PPersistencia;

import java.io.IOException;

public class MainPersistencia {

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Archivo ar=new Archivo("Personas1.dat");
        /*ar.Crear();*/
        ar.Adicionar();
        ar.listar();
    }
    
}
