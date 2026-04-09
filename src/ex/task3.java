package ex;

// Первый суперкласс
class FirstClass {
    public int number;

    public FirstClass(int number) {
        this.number = number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    @Override
    public String toString() {
        return "FirstClass: number = " + number;
    }
}

// Второй подкласс
class SecondClass extends FirstClass {
    public char symbol;

    public SecondClass(int number, char symbol) {
        super(number);
        this.symbol = symbol;
    }

    public void setValues(int number, char symbol) {
        super.setNumber(number);
        this.symbol = symbol;
    }

    @Override
    public String toString() {
        return "SecondClass: number = " + number + ", symbol = " + symbol;
    }
}

// Третий подкласс
class ThirdClass extends SecondClass {
    public String text;

    public ThirdClass(int number, char symbol, String text) {
        super(number, symbol);
        this.text = text;
    }

    public void setValues(int number, char symbol, String text) {
        super.setValues(number, symbol);
        this.text = text;
    }

    @Override
    public String toString() {
        return "ThirdClass: number = " + number + ", symbol = " + symbol + ", text = " + text;
    }
}

