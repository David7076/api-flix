package br.com.flix.apiFlix.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.flix.apiFlix.model.Filme;
import br.com.flix.apiFlix.model.Produtora;
import br.com.flix.apiFlix.repository.ProdutoraRepository;

@RestController

@RequestMapping("/produtora")
public class ProdutoraController {

    @Autowired
    private ProdutoraRepository repository;

    @PostMapping
    public ResponseEntity<Produtora> create(@RequestBody Produtora produtora) {         
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(produtora));
    }

    @GetMapping("/{id}")    
    public ResponseEntity<Produtora> findById(@PathVariable Long id) { 
        return repository
                .findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());        
    }

    @GetMapping    
    public ResponseEntity<List<Produtora>> findAll() {        
        return ResponseEntity.ok(repository.findAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produtora> update(@PathVariable Long id, 
                                @RequestBody Produtora produtora) {

        Optional<Produtora> optProdutora = repository.findById(id);

        if (optProdutora.isPresent()) {
            produtora.setId(id);
            Produtora produtoraAlterada = repository.save(produtora);
            return ResponseEntity.ok(produtoraAlterada);
        } else {
            return ResponseEntity.notFound().build();
        }     
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) { 
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
 
    }
}
