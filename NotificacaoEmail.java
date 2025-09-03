class NotificacaoEmail implements Notificacao{
    public void enviar(String mensagem){
        System.out.println("Enviando email com a mensagem: " + mensagem);
    }  
}


