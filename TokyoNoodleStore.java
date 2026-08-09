public class TokyoNoodleStore extends NoodleStore{
    
    @Override
    public Noodle createNoodle(String type){
        if(type == "うどん"){
            return new TokyoUdon(type);
        }
        if(type == "そば"){
            return new TokyoSoba(type);
        }else return null;
    }
    public void orderNoodle(String noodle){
        createNoodle(noodle);
        prepare();
    }
}
