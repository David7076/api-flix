package br.com.flix.apiFlix.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;

@Entity
@Table(name = "Produtoras")
@Data
@AllArgsConstructor
public class Produtora {
    
    public Produtora(){
        
    }

    @Id
    private Long id;

    private int numeroFilmesProduzido;

    private int avaliacao;

    @Column(name = "anoCriacao", nullable = false)
    private int anoCriacao;

    @Column(name = "produtora", length = 100, nullable = false)
    private String produtora;


}
