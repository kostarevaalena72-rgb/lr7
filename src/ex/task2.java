package ex;

// Суперкласс
class BaseClass1 {
    private String text;

    public BaseClass1(String text) {
        this.text = text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public int getLength() {
        return text.length();
    }
}

// Подкласс
class DerivedClass extends BaseClass {
    public int number;

    public DerivedClass(String text, int number) {
        super(text);
        this.number = number;
    }

    public void setValues() {
        // Без параметров
    }

    public void setValues(String text) {
        super.setText(text);
    }

    public void setValues(int number) {
        this.number = number;
    }

    public void setValues(String text, int number) {
        super.setText(text);
        this.number = number;
    }
}

