public class OsakaSoba extends Noodle{
    final String condiment = "アゲ";
    OsakaSoba(String name){
        this.name = name;
    }
    
    @Override
    public void addCondiments(){
        System.out.println(condiment+"を入れます");
    }
}
