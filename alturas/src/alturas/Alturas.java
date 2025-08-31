/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package alturas;

import entities.Pessoa;
import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author alison
 */
public class Alturas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        System.out.println("Quantas pessoas serão digitadas: ");
        int n = sc.nextInt();
        sc.nextLine();
        Pessoa [] p = new Pessoa[n];
        
        for(int i =0; i<n; i++){
            
            System.out.println("Digite o nome da "+ (i + 1) +  " Pessoas:");
            String nome = sc.nextLine();
            System.out.println("Digite a idade");
            int idade = sc.nextInt();
            System.out.println("Digite a altura: ");
            double altura = sc.nextDouble();
            sc.nextLine();
            p[i] = new Pessoa(nome, idade, altura);
            
        }
        double sAltura = 0;
        int menores = 0;
        String nome_menores = "";
        for(int i = 0; i<n; i++){
            sAltura += p[i].getAltura();
            System.out.println("");
            if(p[i].getIdade() < 16){
                menores += 1;
                nome_menores += p[i].getNome() + "\n";
            }
        }
        
        double avgAltura = sAltura / n;
        double pMenores = (double) menores / n * 100.0;
        
        System.out.printf("Altura média : %.2f%n", avgAltura);
        System.out.printf("Pessoas com menos de 16 anos: %.2f%%%n", pMenores);
        System.out.println(nome_menores);
        
        sc.close();
    }
    
}
