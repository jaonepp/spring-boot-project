package com.web.api.handler;

import javax.swing.*;
import java.util.Date;

public class ResponseError {
    private Date timestamp = new Date();

    public String getStatus() {


        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public int getStatuscode() {
        return statuscode;
    }

    public void setStatuscode(int statuscode) {
        this.statuscode = statuscode;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }

    private String status = "error";
    private int statuscode = 400;
    private String error;

    public void setMessage(String message) {

    }
}
