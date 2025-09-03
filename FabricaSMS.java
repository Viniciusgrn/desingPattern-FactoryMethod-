class FabricaSMS extends FabricaNotificacao{
    @Override
    Notificacao criarNotificacao(){
        return new NotificacaoSMS();
    }
    
}
