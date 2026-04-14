public class Email implements Notification {
    @Override
    public String Notify(String msg){
        String resp = "Email: " + msg;
        System.out.println(resp);
        return resp;
    }
}
