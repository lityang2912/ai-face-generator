package com.lityang.facebuilder;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface FaceVersionRepository extends JpaRepository<FaceVersion, Long> {

    List<FaceVersion> findBySessionIdOrderByVersionNumberAsc(Long sessionId);

    Optional<FaceVersion> findTopBySessionIdOrderByVersionNumberDesc(Long sessionId);
}