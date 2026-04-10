package org.openmrs.module.venantpharmacy.api;

import org.openmrs.annotation.Authorized;
import org.openmrs.api.OpenmrsService;
import org.openmrs.module.venantpharmacy.model.Medicament;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Transactional
public interface MedicamentService extends OpenmrsService {
    
    @Authorized({"Manage Pharmacy"})
    Medicament saveMedicament(Medicament medicament);
    
    @Authorized({"View Pharmacy"})
    Medicament getMedicament(Integer id);
    
    @Authorized({"View Pharmacy"})
    Medicament getMedicamentByUuid(String uuid);
    
    @Authorized({"View Pharmacy"})
    List<Medicament> getAllMedicaments();
    
    @Authorized({"View Pharmacy"})
    List<Medicament> getMedicamentsByCategory(String category);
    
    @Authorized({"View Pharmacy"})
    List<Medicament> getAvailableMedicamentsByCategory(String category);
    
    @Authorized({"Manage Pharmacy"})
    void deleteMedicament(Medicament medicament);
    
    @Authorized({"Manage Pharmacy"})
    void purgeMedicament(Medicament medicament);
}