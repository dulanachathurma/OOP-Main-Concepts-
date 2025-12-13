package ui;

public class Button extends UIElement {
    private String label;

    public Button(boolean isEnabled){
        super(isEnabled);
    }

    public void onClick(){
        System.out.println("Button Clicked");
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
