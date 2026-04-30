package br.com.cadUser;

import java.util.ArrayList;
import java.util.List;

import javax.enterprise.context.RequestScoped;
import javax.inject.Named;

@Named
@RequestScoped
public class Pessoa {

    private String nome;
    private List<String> listaNomes = new ArrayList<>();

    public void adicionar() {
        if (nome != null && !nome.isEmpty()) {
            listaNomes.add(nome);
            nome = ""; // limpa campo
        }
    }

    // getters e setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public List<String> getListaNomes() { return listaNomes; }
    public void setListaNomes(List<String> listaNomes) { this.listaNomes = listaNomes; }
}