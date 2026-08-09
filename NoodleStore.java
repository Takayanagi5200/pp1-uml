public abstract class NoodleStore {
    public void orderNoodle(String noodle){
        createNoodle(String type);
        prepare();
    }
    public abstract Noodle createNoodle(String type);
}
