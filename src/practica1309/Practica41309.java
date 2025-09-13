/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica1309;

import java.util.Scanner;

/**
 *
 * @author PC
 */
public class Practica41309 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int [][]A=new int[3][4];
        int [][]B=new int[3][4];
        int c[]=new int[3];
        int i,j, acum=0;
        Scanner lector=new Scanner(System.in);
        System.out.println("Ingrese los valores de la matriz A: ");
        for(i=0;i<3;i++){
            for (j=0;j<4;j++){
                A[i][j]=lector.nextInt();
            }
        }
        System.out.println("Ingrese los valores de la matriz B: ");
        for(i=0;i<3;i++){
            for (j=0;j<4;j++){
                B[i][j]=lector.nextInt();
            }
        }
        System.out.println("--------------------------------");
        for(i=0;i<3;i++){
            for (j=0;j<4;j++){
                System.out.print("|"+A[i][j]+"|");
            }
            System.out.println(" ");
        }
    }
    
}
