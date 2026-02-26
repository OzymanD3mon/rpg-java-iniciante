/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package rpginiciante;

/**
 *
 * @author pedro_abraxas
 */
public class RpgIniciante {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        System.out.println("--- Iniciando o Sistema de Batalha ---");
        
        //Habilidades do heroi
        String heroi = "Abraxas, o Heroi";
        int vidaHeroi = 100;
        int ataqueHeroi = 15;
        
        //Habilidades do monstro
        String monstro = "Pyramid Head";
        int vidaMonstro = 80;
        int ataqueMonstro = 20;
        
        System.out.println("O herói " + heroi + " entrou na arena com " + vidaHeroi + " de HP!");
        System.out.println("O terrível monstro" + monstro + " apareceu com " + vidaMonstro + " de HP!");
        
        while (vidaMonstro > 0 && vidaHeroi > 0){
            vidaMonstro -= ataqueHeroi;
            System.out.println("Abraxas atacou! O " + monstro + " caiu para " + vidaMonstro + " de HP.");
            
            if (vidaMonstro > 0){
                vidaHeroi -= ataqueMonstro;
                System.out.println("O Pyramid Head revidou! Abraxas caiu para " + vidaHeroi + " de HP.");
                System.out.println("---------------------------------------------------");
                
            }
            
        }
        
        if (vidaHeroi <= 0) {
            System.out.println("VOCÊ MORREU! O terrível Pyramid Head venceu.");
        } else {
            System.out.println("VITÓRIA! O terrível Pyramid Head foi derrotado!");
      }
    }
    
}

