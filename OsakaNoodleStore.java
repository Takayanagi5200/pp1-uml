public class OsakaNoodleStore extends NoodleStore{
    
    @Override
    public Noodle createNoodle(String type){
        if("うどん".equals(type)){
            return new OsakaUdon(type);
        }
        if("そば".equals(type)){
            return new OsakaSoba(type);
        }
        else return null;
    }
    
}
