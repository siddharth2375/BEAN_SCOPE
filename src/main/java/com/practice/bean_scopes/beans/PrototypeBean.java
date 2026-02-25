package com.practice.bean_scopes.beans;


import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class PrototypeBean{
    private final String instanceId;

    public PrototypeBean(){
        this.instanceId=String.valueOf(System.identityHashCode(PrototypeBean.class));
    }
    public String getInstanceId(){
        return instanceId;
    }
}
