/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PPersistencia;

import java.io.*;
public class AddObjectOutputStream extends ObjectOutputStream{

    public AddObjectOutputStream(OutputStream out) throws IOException {
        super(out);
    }
    //sobrecarga de metodos
    @Override
    public void writeStreamHeader() throws IOException 
    {
        this.reset();
    }
    
}
