package in.sp.main.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import in.sp.main.entity.Student;

@Repository
public interface StudentRepository extends MongoRepository<Student, Integer>
{

}
