package com.emerging_five.managment.repository;

import com.emerging_five.managment.entity.IsActive;
import com.emerging_five.managment.entity.Role;
import com.emerging_five.managment.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepo extends JpaRepository<User,Integer> {


    @Query("SELECT u FROM User u WHERE u.isActive <> :status")
    List<User> findAllNotDeleted(@Param("status") IsActive status);
    @Query(
            "SELECT u FROM User u " +
                    "WHERE u.isActive <> :deleted " +
                    "AND (:username IS NULL OR u.username = :username) " +
                    "AND (:role IS NULL OR u.role = :role)"
    )
    List<User> findUsers(
            @Param("username") String username,
            @Param("role") Role role,
            @Param("deleted") IsActive deleted
    );
    Optional<User> findById(Integer id);

    User findByUsername(String username);

    Optional<User> findByEmail(String email);


}
