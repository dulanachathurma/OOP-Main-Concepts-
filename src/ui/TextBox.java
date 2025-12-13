package ui;

public class TextBox extends UIElement{
    private String text;

    public TextBox(){
        super(true);
        System.out.println("Text Box");
    }

    public void setText(String text){
        this.text = text;

    }

    public void clear(){
        text = " ";
    }

    @Override
    public String toString() {
        return text;
    }
}
