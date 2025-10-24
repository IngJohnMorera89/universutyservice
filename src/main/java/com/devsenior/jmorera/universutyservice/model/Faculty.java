package com.devsenior.jmorera.universutyservice.model;

public class Faculty {

    private Long code;
    private String name;
    private String adrdres;

    public Faculty(Long code, String name, String adrdres) {
        this.code = code;
        this.name = name;
        this.adrdres = adrdres;
    }

    

    public Faculty() {
    }


    public Long getCode() {
        return code;
    }

    public void setCode(Long code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAdrdres() {
        return adrdres;
    }

    public void setAdrdres(String adrdres) {
        this.adrdres = adrdres;
    }

    

    


}
