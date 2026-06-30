package com.eightfold.transformer.model;

public class Provenance {

    private String field;
    private String source;

    // Stores the source of a value, such as CSV or TXT.
    public Provenance() {
    }

    public Provenance(String field, String source) {
        this.field = field;
        this.source = source;
    }

    public String getField() {
        return field;
    }

    public void setField(String field) {
        this.field = field;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    @Override
    public String toString() {
        return "Provenance{"
                + "field='" + field + '\''
                + ", source='" + source + '\''
                + '}';
    }
}
