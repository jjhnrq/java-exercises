
import static java.util.Arrays.equals;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author JOÃOHENIQUEALMEIDACA
 */
public class Vetores2 {
    public static void main (String[] args) {
    Scanner atv2 = new Scanner (System.in);
    int i = 0;
    
    String[] nomes = new String [10];
        System.out.println("Escreva aqui o nome:");
        
        while(i < nomes.length) {
            System.out.println("Digite o nome:");
            nomes [i] = atv2.nextLine();
            if( ("Pedro").equals( nomes[i])){
            break;
        }
        }
    }
}
