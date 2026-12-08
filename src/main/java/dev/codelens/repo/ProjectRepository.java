package dev.codelens.repo;
import dev.codelens.model.AnalysisProject;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProjectRepository extends JpaRepository<AnalysisProject, Long> {}
