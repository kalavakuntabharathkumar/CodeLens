package dev.codelens.repo;
import dev.codelens.model.CodeMethod;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface MethodRepository extends JpaRepository<CodeMethod, Long> {
    List<CodeMethod> findByProjectId(Long projectId);
    void deleteByProjectId(Long projectId);
}
