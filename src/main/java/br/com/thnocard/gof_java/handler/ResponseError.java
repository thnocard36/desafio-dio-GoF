package br.com.thnocard.gof_java.handler;

import java.util.Date;

public class ResponseError {

    private Date timeStamper = new Date();
    private String status = "erro";
    private int statusCode = 400;
    private String error;

    public Date getTimeStamper() {
        return timeStamper;
    }

    public void setTimeStamper(Date timeStamper) {
        this.timeStamper = timeStamper;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }
}