/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.maincardapio;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Davi Marques
 */
public class Cardapio {
    Scanner entrada = new Scanner(System.in);
    
    public String nome;
    public String descricao;
    public boolean disponivel;
    public String categoria;
    List<String> comida = new ArrayList<> ();
    List<Double> preco = new ArrayList<> ();
    
    public Cardapio (String nome, String descricao, String categoria) {
        this.nome = nome;
        this.descricao = descricao;
        this.categoria = categoria;
                
    }
    public void adicionarItemDoCardapio () {
        System.out.println("Adicione um Item ao Cardapio");
        
        for (int i = 0; i < 3; i ++) {
            System.out.println("Digite a comida que dejesa cadastrar:");
            String cm = entrada.nextLine();
            comida.add(cm);
            
            System.out.println("Digite o preco:");
            double pr = entrada.nextDouble();
            entrada.nextLine();
            preco.add(pr);
        }
    }
        public void removerItemDoCardapio () {
            System.out.println("Digite a posicao do alimento que deseja remover: 0,1,2");
            int editar = entrada.nextInt();
            entrada.nextLine();
            comida.remove(editar);
            
        }
        public void editarItemDoCardapio () {
            System.out.println("Digite a posicao do alimento que voce quer editar, 0,1,2:");
            int editar = entrada.nextInt();
            entrada.nextLine();
            
            System.out.println("Digite o nome do novo alimento:");
            String novoNome = entrada.nextLine();
            comida.set(editar, novoNome);
            
            System.out.println("Alimento atualizado com sucesso!");
            System.out.println(comida);
            
            System.out.println("Digite a posicao que voce quer atulizar o preco: 0,1,2");
            int editarPreco = entrada.nextInt();
            entrada.nextLine();
            
            System.out.println("Digite o novo preco:");
            double novoPreco = entrada.nextDouble();
            entrada.nextLine();
            preco.set(editarPreco,novoPreco);
            
            System.out.println("Preco atualizado com sucesso!");
            System.out.println(preco);
        }
        public void visualizarItemDoCardapio () {
            System.out.println("Comida:" + comida.get(0) + preco.get(0) + "/ " + comida.get(1) + preco.get(1) + "/ " + comida.get(2) + preco.get(2) + ". ");
        }
}

        
            

        
    

