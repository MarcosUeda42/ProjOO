public class SMS implements Notification {
    @Override
    public String Notify(String msg){
        String resp = "SMS: " + msg;
        System.out.println(resp);
        return resp;
    }
}