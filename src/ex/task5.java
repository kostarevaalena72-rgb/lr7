package ex;

// Суперкласс
class BaseClass {
    private String text;

    public BaseClass(String text) {
        this.text = text;
    }

    public void displayInfo() {
        System.out.println("BaseClass: text = " + text);
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }
}

// Первый подкласс
class SubClass1 extends BaseClass {
    protected int number;

    public SubClass1(String text, int number) {
        super(text);
        this.number = number;
    }

    @Override
    public void displayInfo() {
        System.out.println("SubClass1: text = " + super.text + ", number = " + number);
    }
}

// Второй подкласс
class SubClass2 extends BaseClass {
    protected char symbol;

    public SubClass2(String text, char symbol) {
        super(text);
        this.symbol = symbol;
    }

    @Override
    public void displayInfo() {
        System.out.println("SubClass2: text = " + super.text + ", symbol = " + symbol);
    }
}


