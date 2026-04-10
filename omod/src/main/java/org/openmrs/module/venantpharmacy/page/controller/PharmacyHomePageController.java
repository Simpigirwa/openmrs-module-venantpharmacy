package org.openmrs.module.venantpharmacy.page.controller;

import org.openmrs.ui.framework.page.PageModel;
import org.springframework.stereotype.Controller;

@Controller
public class PharmacyHomePageController {

    public void get(PageModel model) {
        model.addAttribute("title", "Venant Pharmacy");
    }
}