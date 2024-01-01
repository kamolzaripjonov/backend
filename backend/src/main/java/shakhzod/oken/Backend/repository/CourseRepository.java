package shakhzod.oken.Backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import shakhzod.oken.Backend.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
