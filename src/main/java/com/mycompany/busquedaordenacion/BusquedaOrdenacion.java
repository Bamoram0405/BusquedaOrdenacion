
package com.mycompany.busquedaordenacion;

public class BusquedaOrdenacion {

    public static void main(String[] args) {
       //Escribe un programa que incluya una matriz bidimensional
       //(puede ser una matriz pequeña de 3x3) con valores numéricos.
       
       int [][] matriz={
           
           {4,5,6},
           {2,9,5},
           {3,4,1},
       };
       
       // Implementa una función que realice una búsqueda en la matriz para 
       //encontrar un valor específico que definas.
       
       int buscar=9;
       int valor=buscar;
       int[] pos=buscar(matriz, valor);
       
       if(pos[0]!=-1){
           System.out.println("Valor encontrado");
           System.out.println("Fila: "+pos[0]+", Columna"+pos[1]);
       } else{
           System.out.println("Valor no encontrado");
       }
       
    }
    
    //Muestra un mensaje que indique si el valor se encontró o no,
    //y muestra su posición en la matriz si se encontró.
    
    //Si encuentra el valor en la matriz, me va a devolver la fila y la columna
    //en donde se encuentra 
    //caso contrario me va a devolver -1 y -1
    
    static int[] buscar( int [][] matriz, int valor){
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if(matriz[i][j] == valor) {
                    return new int[]{i, j};
                    
                }
            }
        }
        return new int[]{-1, -1}; 
        
    }
}
