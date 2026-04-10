package org.openmrs.module.venantpharmacy;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.openmrs.module.BaseModuleActivator;

public class VenantpharmacyActivator extends BaseModuleActivator {
	
	private Log log = LogFactory.getLog(this.getClass());
	
	@Override
	public void started() {
		log.info("=========================================");
		log.info("Venant Pharmacy Module Started Successfully");
		log.info("Pharmacy link added to OpenMRS homepage");
		log.info("=========================================");
	}
	
	@Override
	public void stopped() {
		log.info("Venant Pharmacy Module Stopped");
	}
}
