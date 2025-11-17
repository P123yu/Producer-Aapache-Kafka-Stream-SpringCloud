package com.live.DashbaordProducer.model;


public class Dashboard {

//    @AsyncApiPayload // <- The annotation marker
    private String name;

    private String design;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesign() {
        return design;
    }

    public void setDesign(String design) {
        this.design = design;
    }
}
