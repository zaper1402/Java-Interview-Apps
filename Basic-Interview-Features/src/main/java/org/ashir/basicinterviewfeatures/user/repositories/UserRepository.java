package org.ashir.basicinterviewfeatures.user.repositories;

import org.ashir.basicinterviewfeatures.user.dao.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Page<User> findAllByNameContaining(String name, Pageable pageable);
}
