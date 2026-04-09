package ex;
// Суперкласс
class SuperClass {
    final String text;

    public SuperClass(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return "SuperClass: text = " + text;
    }
}

// Подкласс
class SubClass extends SuperClass {
    private String additionalText;

    public SubClass(String text) {
        super(text);
    }

    public SubClass(String text, String additionalText) {
        super(text);
        this.additionalText = additionalText;
    }

    @Override
    public String toString() {
        return "SubClass: text = " + super.text + ", additionalText = " + additionalText;
    }
}


