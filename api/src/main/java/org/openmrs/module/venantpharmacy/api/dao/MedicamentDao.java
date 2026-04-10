package org.openmrs.module.venantpharmacy.api.dao;

import org.openmrs.module.venantpharmacy.model.Medicament;
import java.util.List;

public interface MedicamentDao {
    Medicament saveMedicament(Medicament medicament);
    Medicament getMedicament(Integer id);
    Medicament getMedicamentByUuid(String uuid);
    List<Medicament> getAllMedicaments();
    List<Medicament> getMedicamentsByCategory(String category);
    List<Medicament> getAvailableMedicamentsByCategory(String category);
    void deleteMedicament(Medicament medicament);
    void purgeMedicament(Medicament medicament);
}