package dip;

public class Notification {
    private MessageService messageService;

    // Constructor injection
    public Notification(MessageService messageService) {
        this.messageService = messageService;
    }

    public void send(String msg) {
        messageService.sendMessage(msg);
    }
}
