public abstract class NoodleStore {

    public Noodle orderNoodle(String noodle){
        //orderNoodle内部ではcreateNoodleとprepareを呼び出す
        Noodle orderedNoodle = createNoodle(noodle);
        //prepare();
        orderedNoodle.prepare();
        return  orderedNoodle;
    }
    public abstract Noodle createNoodle(String type);
}
