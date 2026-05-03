package ma.formations.rest.repositories;

import ma.formations.rest.entites.Permission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PermissionRepository extends JpaRepository<Permission, Long> {
    Optional<Permission> findByAuthority(String permissionName);
}
