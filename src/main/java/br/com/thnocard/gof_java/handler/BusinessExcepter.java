package br.com.thnocard.gof_java.handler;

public class BusinessExcepter extends RuntimeException {

    public BusinessExcepter(String messagem) {
        super(messagem);
    }

    public BusinessExcepter(String messagem, Object ... params) {
        super(String.format(messagem, params));
    }

}