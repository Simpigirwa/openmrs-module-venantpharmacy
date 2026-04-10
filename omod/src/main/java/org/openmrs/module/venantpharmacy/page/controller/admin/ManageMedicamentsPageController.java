package org.openmrs.module.venantpharmacy.page.controller.admin;

import org.openmrs.ui.framework.page.PageModel;
import org.springframework.stereotype.Controller;

@Controller
public class ManageMedicamentsPageController {

    public void get(PageModel model) {
        model.addAttribute("title", "Manage Medicaments");
    }

    public String post(PageModel model) {
        return "redirect:venantpharmacy/pharmacyHome";
    }
}