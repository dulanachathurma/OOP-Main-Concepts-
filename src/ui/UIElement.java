package ui;

public class UIElement {

    protected boolean isEnabled = true;
    public UIElement(boolean isEnabled){

        this.isEnabled = isEnabled;
        System.out.println("UI Element");
    }
    public void enable(){
        isEnabled = true;

    }

    public void disabled() {
        isEnabled = false;
    }

    public boolean isEnabled() {
        return isEnabled;
    }

}
