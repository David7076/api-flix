package br.com.flix.apiFlix.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;

@Entity
@Table(name = "filmes")
@Data
@AllArgsConstructor
public class Filme {

    public Filme(){
        
    }

    @Id
    private Long id;

    @Column(name = "numeroLikes")
    private int numeroLikes;

    @Column(name = "nome", length = 100 ,nullable = false)
    private String nome;

    @Column(name = "categoria", length = 30)
    private String categoria;

    @Column(name = "produtora", length = 100 ,nullable = false)
    private String  produtora;

    
}
