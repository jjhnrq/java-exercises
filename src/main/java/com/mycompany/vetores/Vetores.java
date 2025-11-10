/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.vetores;

import java.util.Scanner;

/**
 *
 * @author JOÃOHENIQUEALMEIDACA
 */
public class Vetores {

    public static void main(String[] args) {
        Scanner atv = new Scanner (System.in); //recebe os valores do usuário no terminal.
        int[] numeros = new int[10]; // armazena 10 números (ints) do 0 até o 9
        int i = 0; // o índice começa do 0.
        
        while (i < numeros.length) {
            System.out.println("Digite o valor para" + i + ":");
            numeros [i] = atv.nextInt();
            i++;
                    }
      
        System.out.println("\nValores armazenados:");
         i = 0;
         while (i < numeros.length) {
             System.out.println("Posicao" + i + ":" + numeros[i]);
             i++;
         }
    }
}
