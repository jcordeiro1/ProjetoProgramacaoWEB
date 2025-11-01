package com.lucasmartins.projetoweb.model.repository.impl;
import java.util.List;

import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.stereotype.Repository;

import com.lucasmartins.projetoweb.model.repository.TurmaRepository;
import com.lucasmartins.projetoweb.model.repository.entity.TurmaEntity;

import jakarta.persistence.EntityManager;

@Repository
public class TurmaRepositoryJpaImpl
        extends SimpleJpaRepository<TurmaEntity, Integer>
        implements TurmaRepository {

    private final EntityManager em;

    // o Spring injeta o EntityManager aqui
    public TurmaRepositoryJpaImpl(EntityManager em) {
        // diz para o SimpleJpaRepository qual entidade e qual id
        super(TurmaEntity.class, em);
        this.em = em;
    }

    // ---------------------------------------------------------
    // MÉTODO CUSTOMIZADO QUE A INTERFACE PEDIU
    // (se na sua TurmaEntity o campo é "name", usamos name;
    // se for "nome", troque aqui.)
    // ---------------------------------------------------------
    @Override
    public TurmaEntity findByNome(String nome) {
        List<TurmaEntity> lista = em.createQuery(
                        "select t from TurmaEntity t " +
                                "where lower(t.name) like lower(:nome)",
                        TurmaEntity.class)
                .setParameter("nome", "%" + nome + "%")
                .setMaxResults(1)
                .getResultList();

        return lista.isEmpty() ? null : lista.get(0);
    }
}
