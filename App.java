public class App {
    public static void main(String[] args) throws Exception {
        FabricaNotificacao fabrica1 = new FabricaEmail();
        Notificacao email = fabrica1.criarNotificacao();
        email.enviar("Teste teste");

        FabricaNotificacao fabrica2 = new FabricaSMS();
        Notificacao sms = fabrica2.criarNotificacao();
        sms.enviar("Teste teste");
    }
}
