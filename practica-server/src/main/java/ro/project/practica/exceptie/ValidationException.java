package ro.project.practica.exceptie;

public class ValidationException extends RuntimeException{
    private Object data;
    public ValidationException(final String messagge){
        super(messagge);
    }

    public ValidationException(final String messagge,final Object data){
        super(messagge);
        this.data=data;
    }

    public Object getData() {
        return data;
    }
}
