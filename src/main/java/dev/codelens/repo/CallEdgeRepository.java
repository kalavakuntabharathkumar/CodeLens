package dev.codelens.repo;
import dev.codelens.model.CallEdge;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface CallEdgeRepository extends JpaRepository<CallEdge, Long> {
    List<CallEdge> findByProjectId(Long projectId);
    void deleteByProjectId(Long projectId);
}
