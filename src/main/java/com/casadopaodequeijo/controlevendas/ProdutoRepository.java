package com.casadopaodequeijo.controlevendas;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    // Como estão na mesma pasta, ele acha o "Produto" automaticamente sem dar erro!
}
