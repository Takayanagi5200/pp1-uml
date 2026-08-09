public class OsakaUdon extends Noodle{
    final String condiment = "ちくわ";
    OsakaUdon(String name){
        this.name = name;
    }
    @Override
    public void addCondiments(){
        System.out.println(condiment+"を入れます");
    }
}
