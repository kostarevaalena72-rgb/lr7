package ex;

// Первый класс в цепочке наследования
class SymbolClass {
    // Открытое символьное поле
    public char symbol;

    // Конструктор с параметром
    public SymbolClass(char symbol) {
        this.symbol = symbol;
    }

    // Конструктор копирования
    public SymbolClass(SymbolClass obj) {
        this.symbol = obj.symbol;
    }

    @Override
    public String toString() {
        return "SymbolClass: symbol = " + symbol;
    }
}

// Второй класс в цепочке наследования
class TextClass extends SymbolClass {
    // Открытое текстовое поле
    public String text;

    // Конструктор с параметрами
    public TextClass(char symbol, String text) {
        super(symbol);
        this.text = text;
    }

    // Конструктор копирования
    public TextClass(TextClass obj) {
        super(obj);
        this.text = obj.text;
    }

    @Override
    public String toString() {
        return "TextClass: symbol = " + symbol + ", text = " + text;
    }
}

// Третий класс в цепочке наследования
class NumberClass extends TextClass {
    // Открытое целочисленное поле
    public int number;

    // Конструктор с параметрами
    public NumberClass(char symbol, String text, int number) {
        super(symbol, text);
        this.number = number;
    }

    // Конструктор копирования
    public NumberClass(NumberClass obj) {
        super(obj);
        this.number = obj.number;
    }

    @Override
    public String toString() {
        return "NumberClass: symbol = " + symbol + ", text = " + text + ", number = " + number;
    }
}


