public class TokyoUdon extends Noodle{
    final String condiment = "ちくわ";
    TokyoUdon(String name){
        this.name = name;
    }
    @Override
    public void addCondiments(){
        System.out.println(condiment+"を入れます");
    }
}
