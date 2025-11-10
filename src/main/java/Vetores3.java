
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author JOÃOHENIQUEALMEIDACA
 */
public class Vetores3 {
    public static void main (String[] args){
        
        Scanner atv3 = new Scanner (System.in);
        int quantidade;
        int i;
        
        System.out.println("Digite aqui a quantidade de amigos que você possui");
        quantidade = atv3.nextInt();
        atv3.nextLine();
        String[] amigos = new String [quantidade];
        
        for(i = 0; i < amigos.length; i++){
            System.out.println("Digite aqui o nome do seu amigo:");
            amigos[i] = atv3.nextLine();
                 
            
        }
        
        System.out.println("Estes são os usuários (amigos) cadastrados");
        for(i = 0; i < amigos.length; i++){
            System.out.println(amigos[i]);
        }
                            
       
    }
}
