package org.openmrs.module.venantpharmacy.api.dao.hibernate;

import org.hibernate.SessionFactory;
import org.openmrs.module.venantpharmacy.api.dao.MedicamentDao;
import org.openmrs.module.venantpharmacy.model.Medicament;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import java.util.List;

@Repository
public class HibernateMedicamentDao implements MedicamentDao {
    
    @Autowired
    private SessionFactory sessionFactory;
    
    @Override
    public Medicament saveMedicament(Medicament medicament) {
        sessionFactory.getCurrentSession().saveOrUpdate(medicament);
        return medicament;
    }
    
    @Override
    public Medicament getMedicament(Integer id) {
        return sessionFactory.getCurrentSession().get(Medicament.class, id);
    }
    
    @Override
    public Medicament getMedicamentByUuid(String uuid) {
        CriteriaBuilder cb = sessionFactory.getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Medicament> query = cb.createQuery(Medicament.class);
        Root<Medicament> root = query.from(Medicament.class);
        query.select(root).where(cb.equal(root.get("uuid"), uuid));
        return sessionFactory.getCurrentSession().createQuery(query).uniqueResult();
    }
    
    @Override
    public List<Medicament> getAllMedicaments() {
        CriteriaBuilder cb = sessionFactory.getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Medicament> query = cb.createQuery(Medicament.class);
        Root<Medicament> root = query.from(Medicament.class);
        query.select(root).where(cb.equal(root.get("retired"), false));
        return sessionFactory.getCurrentSession().createQuery(query).list();
    }
    
    @Override
    public List<Medicament> getMedicamentsByCategory(String category) {
        CriteriaBuilder cb = sessionFactory.getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Medicament> query = cb.createQuery(Medicament.class);
        Root<Medicament> root = query.from(Medicament.class);
        query.select(root).where(
            cb.and(
                cb.equal(root.get("category"), category),
                cb.equal(root.get("retired"), false)
            )
        );
        return sessionFactory.getCurrentSession().createQuery(query).list();
    }
    
    @Override
    public List<Medicament> getAvailableMedicamentsByCategory(String category) {
        CriteriaBuilder cb = sessionFactory.getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Medicament> query = cb.createQuery(Medicament.class);
        Root<Medicament> root = query.from(Medicament.class);
        query.select(root).where(
            cb.and(
                cb.equal(root.get("category"), category),
                cb.equal(root.get("retired"), false),
                cb.equal(root.get("hideItem"), false)
            )
        );
        return sessionFactory.getCurrentSession().createQuery(query).list();
    }
    
    @Override
    public void deleteMedicament(Medicament medicament) {
        medicament.setRetired(true);
        sessionFactory.getCurrentSession().saveOrUpdate(medicament);
    }
    
    @Override
    public void purgeMedicament(Medicament medicament) {
        sessionFactory.getCurrentSession().delete(medicament);
    }
}