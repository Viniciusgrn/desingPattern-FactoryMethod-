class FabricaPush extends FabricaNotificacao{
    @Override
    Notificacao criarNotificacao(){
        return new NotificacaoPush();
    }
    
}
