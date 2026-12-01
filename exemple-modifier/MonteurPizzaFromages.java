package exemple.model;

public class MonteurPizzaFromages extends MonteurPizza {
    public void monterPate()      { pizza.setPate("fine"); }
    public void monterSauce()     { pizza.setSauce("creme"); }
    public void monterGarniture() { pizza.setGarniture("mozzarella+chevre+gorgonzola"); }
}
