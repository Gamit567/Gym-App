package GYM.Backend.Service;

import GYM.Backend.Entites.Classes;
import GYM.Backend.Exceptions.ClassNotFound;
import GYM.Backend.Repositories.ClassesRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;


@Service
public class ClassesService {
    private final ClassesRepository classesRepository;

    public ClassesService(ClassesRepository classesRepository) {
        this.classesRepository = classesRepository;
    }

    @Transactional
    public Classes createClass(String name, Date start, int capacity){
        Classes new_class = new Classes();
        new_class.setName(name);
        new_class.setStart_date(start);
        new_class.setCapacity(capacity);
        return classesRepository.save(new_class);

    }

    @Transactional
    public Classes cancel_class(long class_id){
        Classes new_class = classesRepository.findById(class_id) .orElseThrow(() -> new ClassNotFound("class not found"));
        new_class.setFinished(Boolean.TRUE);
        return new_class;
    }
    @Transactional
    public List<Classes> findAll(){
        return classesRepository.findAll();

    }

}
