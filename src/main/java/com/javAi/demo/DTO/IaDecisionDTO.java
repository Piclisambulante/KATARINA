package com.javAi.demo.DTO;

public class IaDecisionDTO {

    private String intent;
    private String summary;
    private boolean escalateToHuman;

    public String getIntent() {
        return intent;
    }

    public void setIntent(String intent) {
        this.intent = intent;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public boolean isEscalateToHuman() {
        return escalateToHuman;
    }

    public void setEscalateToHuman(boolean escalateToHuman) {
        this.escalateToHuman = escalateToHuman;
    }
}
