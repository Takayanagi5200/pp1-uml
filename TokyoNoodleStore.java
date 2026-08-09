public class TokyoNoodleStore extends NoodleStore{
    
    @Override
    public Noodle createNoodle(String type){
        if("うどん".equals(type)){
            return new TokyoUdon(type);
        }
        if("そば".equals(type)){
            return new TokyoSoba(type);
        }else return null;
    }
    
}
