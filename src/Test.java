public class Test {
    void teste_instance(){
        Config_Global config = Config_Global.getInstance();
        config.setConfig();
    }
    void teste_notification(){
        
        Notification a = NotificationFactory.create_Email();
        Notification b = NotificationFactory.create_SMS();
        Notification c = NotificationFactory.create_Push();

        Proxy_Notification aProxy = new Proxy_Notification(a);
        Proxy_Notification bProxy = new Proxy_Notification(b);
        Proxy_Notification cProxy = new Proxy_Notification(c);

        aProxy.Notify("Trabalho");
        bProxy.Notify("Fatura");
        cProxy.Notify("Tempestade");

        Notification d = NotificationFactory.create_SMS();
        SMS_Adapter dAdapter = new SMS_Adapter((SMS) d);  // Cast para SMS
        dAdapter.enviar();

    }
}
