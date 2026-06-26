package com.floresdecarbono.helpdesk.repositories;

import com.floresdecarbono.helpdesk.models.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
