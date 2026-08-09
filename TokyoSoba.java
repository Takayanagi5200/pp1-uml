public class TokyoSoba extends Noodle{
    final String condiment = "ワカメ";
    TokyoSoba(String name){
        this.name = name;
    }
    
    @Override
    public void addCondiments(){
        System.out.println(condiment+"を入れます");
    }
}
