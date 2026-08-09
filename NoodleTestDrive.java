public class NoodleTestDrive {
    public static void main(String[] args){
        System.out.println("23-1-211-0266");

        NoodleStore OsakaStore = new OsakaNoodleStore();
        NoodleStore tokyoStore = new TokyoNoodleStore();


        System.out.println("太郎が注文");
        Noodle noodle = tokyoStore.orderNoodle("うどん");
        System.out.println("太郎の注文は"+ noodle.getName());

        System.out.println("花子が注文");
        noodle = tokyoStore.orderNoodle( "そば");
        System.out.println("花子の注文は"+ noodle.getName());

        System.out.println("次郎が注文");
        noodle = OsakaStore.orderNoodle("そば");
        System.out.println("次郎の注文は"+ noodle.getName());
    }
}
