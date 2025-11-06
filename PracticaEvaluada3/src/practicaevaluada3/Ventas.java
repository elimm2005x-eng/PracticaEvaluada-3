/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicaevaluada3;

import javax.swing.JOptionPane;

/**
 *
 * @author elimm
 */
public class Ventas {
    
    private int dia;
    private int cantArroz;
    private int cantAzucar;
    private int cantLeche; 

    public Ventas(int dia, int cantArroz, int cantAzucar, int cantLeche) {
        this.dia = dia;
        this.cantArroz = cantArroz;
        this.cantAzucar = cantAzucar;
        this.cantLeche = cantLeche;
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public int getCantArroz() {
        return cantArroz;
    }

    public void setCantArroz(int cantArroz) {
        this.cantArroz = cantArroz;
    }

    public int getCantAzucar() {
        return cantAzucar;
    }

    public void setCantAzucar(int cantAzucar) {
        this.cantAzucar = cantAzucar;
    }

    public int getCantLeche() {
        return cantLeche;
    }

    public void setCantLeche(int cantLeche) {
        this.cantLeche = cantLeche;
    }
    
    public static void crearMatrizVentas(){
        
        int fila = 7;
        int columna = 3;
        String matriz [][] = new String [fila][columna];
        
        llenarMatrizVentas(matriz, fila, columna);
        imprimeMatrizVentas(matriz, fila, columna);
     
    }
    
    public static void llenarMatrizVentas(String[][] matriz, int fila, int columna){
        
        for (int i = 0; i < fila; i++) {
            for (int j = 0; j < columna; j++) {
                if (i==0 && j==0 || i==1 && j==0 || i==2 && j==0 || i==3 && j==0 || i==4 && j==0 || i==5 && j==0 || i==6 && j==0){
                    matriz[i][j]=(JOptionPane.showInputDialog("Digite la cantidad de productos vendidos de arroz:"));
                }
                if (i==0 && j==1 || i==1 && j==1 || i==2 && j==1 || i==3 && j==1 || i==4 && j==1 || i==5 && j==1 || i==6 && j==1){
                    matriz[i][j]=JOptionPane.showInputDialog("Digite la cantidad de productos vendidos de azúcar:");
                
                }
                if (i==0 && j==2 || i==1 && j==2 || i==2 && j==2 || i==3 && j==2 || i==4 && j==2 || i==5 && j==2 || i==6 && j==2){
                    matriz[i][j]=JOptionPane.showInputDialog("Digite la cantidad de productos vendidos de leche:");
                }
               
                
            }
        }
        
    }
    public static void imprimeMatrizVentas(String[][] matriz, int fila, int columna){
        String resultado = "";
         
        for (int i = 0; i < fila; i++) {
            for (int j = 0; j < columna; j++) {
                if (i==0 && j==0 || i==0 && j==1 || i==0 && j==2){
                    resultado+="Lunes vendio"+ matriz[i][j]+ ":"; 
                }
                if (i==1 && j==0 || i==1 && j==1 && i==1 && j==2){
                    resultado+="Martes vendio"+ matriz[i][j]+ ":"; 
                }
                if (i==2 && j==0|| i==2 && j==1 || i==2 && j==2){
                    resultado+="Miercoles vendio"+ matriz[i][j]+ ":"; 
                }
                if (i==3 && j==0|| i==3 && j==1 || i==3 && j==2){
                    resultado+="Jueves vendio"+ matriz[i][j]+ ":"; 
                }
                if (i==4 && j==0|| i==4 && j==1 || i==4 && j==2){
                    resultado+="Viernes vendio"+ matriz[i][j]+ ":"; 
                }
                if (i==5 && j==0|| i==5 && j==1 || i==5 && j==2){
                    resultado+="Sabado vendio"+ matriz[i][j]+ ":"; 
                }
                if (i==6 && j==0|| i==6 && j==1 ||i==6 && j==2){
                    resultado+="Domingo vendio"+ matriz[i][j]+ ":"; 
                }
            }
            
            resultado+="\n";
        }
        JOptionPane.showMessageDialog(null, resultado);
    }
    
 
}
