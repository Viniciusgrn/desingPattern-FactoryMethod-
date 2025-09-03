class FabricaEmail extends FabricaNotificacao{
    @Override
    Notificacao criarNotificacao(){
        return new NotificacaoEmail();
    }
    
}
