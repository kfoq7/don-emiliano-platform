package pe.donemiliano.system.branches.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import pe.donemiliano.system.branches.domain.Branch;

@Repository
public interface BranchRepository extends JpaRepository<Branch, UUID> {
}
