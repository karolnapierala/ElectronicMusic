package com.sample;

import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

public class Main {
    public static void main(String[] args) {
        ResourceCatalog catalog = new ResourceCatalog("data/resources.json");
        Gui gui = new Gui(catalog);

        KieServices ks = KieServices.Factory.get();
        KieContainer kContainer = ks.getKieClasspathContainer();
        KieSession kSession = kContainer.newKieSession("ksession-rules");

        try {
            kSession.setGlobal("gui", gui);
            kSession.fireAllRules();
        } finally {
            kSession.dispose();
        }
    }
}