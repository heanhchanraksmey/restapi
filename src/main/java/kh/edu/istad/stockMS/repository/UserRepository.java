package kh.edu.istad.stockMS.repository;

import kh.edu.istad.stockMS.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    //native SQL Query vs JPQL
    @Query(
            //Query
//            value = """
//            SELECT EXISTS(
//                SELECT *
//            FROM m2_users
//            WHERE username = ?1
//            )
//""",
//            nativeQuery = true

    value = """
            SELECT EXISTS(
                SELECT u.id , u.username
            FROM User AS u
            WHERE u.username = ?1
            )
""",
    nativeQuery = false
    )
    boolean checkUsername(String username);


     boolean existsByUsername(String username);
    /**
     * SELECT EXISTS(
     *     SELECT *
     *     FROM m2_users
     *     WHERE id = '2dddbea3-6799-481a-be05-db67665a8238'
     * );
     */


    Optional<User> findByUsername(String username);
    Optional <User> findByUsernameAndIsActive(String username, boolean isActive);

    //expected result->
    List<User> findByIsActive(boolean isActive);
}

