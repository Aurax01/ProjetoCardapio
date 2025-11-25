/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.maincardapio;

import java.util.Scanner;

/**
 *
 * @author Davi Marques
 */
public class MainCardapio {

    public static void main(String[] args) {
       Scanner entrada = new Scanner(System.in);
       
        Cardapio c = new Cardapio ("Restaurante do Davi", "Alimentos", "Cardapio");
       c.visualizarItemDoCardapio();
        System.out.println("Escolha uma opcao:");
        System.out.println("1 - Cadastrar Cardapio:");
        System.out.println("2 - Remover Item do Cardapio");
        System.out.println("3 - Editar Item do Cardapio:");
        System.out.println("4 - Visualizar Cardapio:");
        int opcao = entrada.nextInt();
        entrada.nextLine();
        
       switch (opcao) {
           case 1:
               System.out.println("1 - Cadastrar Cardapio:");
               c.adicionarItemDoCardapio();
               
           case 2:
               System.out.println("2 - Remover Item do Cardapio:");
               c.removerItemDoCardapio();
               
           case 3:
               System.out.println("3 - Editar Item do Cardapio:");
               c.editarItemDoCardapio();
               
           case 4:
               System.out.println("4 - Visualizar Cardapio:");
             
               
           default:
               System.out.println("Opcao invalida - Reinicie o programa.");
       }
            
            
            
                    
                    
            
        }
        
    }

