package org.openmrs.module.venantpharmacy.api.impl;

import org.openmrs.api.impl.BaseOpenmrsService;
import org.openmrs.module.venantpharmacy.api.MedicamentService;
import org.openmrs.module.venantpharmacy.api.dao.MedicamentDao;
import org.openmrs.module.venantpharmacy.model.Medicament;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class MedicamentServiceImpl extends BaseOpenmrsService implements MedicamentService {
    
    @Autowired
    private MedicamentDao dao;
    
    @Override
    public Medicament saveMedicament(Medicament medicament) {
        if (medicament.getUuid() == null) {
            medicament.setUuid(UUID.randomUUID().toString());
        }
        return dao.saveMedicament(medicament);
    }
    
    @Override
    public Medicament getMedicament(Integer id) {
        return dao.getMedicament(id);
    }
    
    @Override
    public Medicament getMedicamentByUuid(String uuid) {
        return dao.getMedicamentByUuid(uuid);
    }
    
    @Override
    public List<Medicament> getAllMedicaments() {
        return dao.getAllMedicaments();
    }
    
    @Override
    public List<Medicament> getMedicamentsByCategory(String category) {
        return dao.getMedicamentsByCategory(category);
    }
    
    @Override
    public List<Medicament> getAvailableMedicamentsByCategory(String category) {
        return dao.getAvailableMedicamentsByCategory(category);
    }
    
    @Override
    public void deleteMedicament(Medicament medicament) {
        dao.deleteMedicament(medicament);
    }
    
    @Override
    public void purgeMedicament(Medicament medicament) {
        dao.purgeMedicament(medicament);
    }
}