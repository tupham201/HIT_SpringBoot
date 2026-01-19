package com.example.tuan10.repository;

import com.example.tuan10.constant.ErrorMessage;
import com.example.tuan10.domain.entity.User;
import com.example.tuan10.exception.NotFoundExceoption;
import com.sun.security.auth.UserPrincipal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    @Query("SELECT u FROM User u WHERE r.id = ?1")
    Optional<User> findById(Long id);

    @Query("SELECT u FROM User u r.name = ?1")
    Optional<User> findByName(String name);

    default User getUser(UserPrincipal currentUser) {
        return findByName(currentUser.getName())
                .orElseThrow(() -> new NotFoundExceoption(ErrorMessage.User.ERR_NOT_FOUND_USERNAME,new String[]{currentUser.getName()}));
    }
}
