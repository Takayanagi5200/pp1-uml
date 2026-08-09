public abstract class Noodle{
    String name;
    public void prepare(){
        boil();
        drain();
        addCondiments();
    }
    private void boil(){
        System.out.println(name+"を茹でます");
    }

    private void drain(){
        System.out.println("湯切りをします");
    }
    public String getName(){
        return this.name;
    }
    public abstract void addCondiments();
}