package ir.maktabsharif.service;

import ir.maktabsharif.model.BaseModel;
import ir.maktabsharif.repository.Repository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

public class Service<T extends BaseModel<Long>> implements BaseService<T, Long> {

    protected final Repository<T> repository;
    private final EntityManager em;
    protected final EntityTransaction transaction;

    public Service(Repository<T> repository) {
        this.repository = repository;
        this.em = repository.getEm();
        this.transaction = em.getTransaction();
    }

    @Override
    public void addOrUpdate(T t) {
        transaction.begin();
        try {
            repository.saveOrUpdate(t);
        } catch (Exception e) {
            transaction.commit();
            throw new RuntimeException(e);
        }
        transaction.commit();
    }

    @Override
    public T findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<T> findAll() {
        return repository.findAll();
    }

    @Override
    public void removeById(Long id) {
        transaction.begin();
        try {
            repository.deleteById(id);
        } catch (Exception e) {
            transaction.commit();
            throw new RuntimeException(e);
        }
        transaction.commit();
    }
}
