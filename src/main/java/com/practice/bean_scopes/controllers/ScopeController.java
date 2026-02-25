package com.practice.bean_scopes.controllers;

import com.practice.bean_scopes.beans.PrototypeBean;
import com.practice.bean_scopes.beans.SingletonBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class ScopeController {

    @Autowired
    private ApplicationContext applicationContext;

    @Autowired
    private SingletonBean singletonBean;

    @GetMapping("/singleton")
    public Map<String,String> singletonTest(){
        SingletonBean s1=applicationContext.getBean(SingletonBean.class);
        SingletonBean s2=applicationContext.getBean(SingletonBean.class);
        SingletonBean s3=singletonBean;

        Map<String,String > result=new LinkedHashMap<>();
        result.put("Injected field",s3.getInstanceId());
        result.put("getBean_call_1",s1.getInstanceId());
        result.put("getBean_call_2",s2.getInstanceId());

        result.put("allSame?",String.valueOf(s1.getInstanceId().equals(s2.getInstanceId())&&s2.getInstanceId().equals(s3.getInstanceId())));
        return result;
    }

    @GetMapping("/prototype")
    public Map<String,String> prototypeTest(){

        PrototypeBean p1=applicationContext.getBean(PrototypeBean.class);
        PrototypeBean p2=applicationContext.getBean(PrototypeBean.class);
        PrototypeBean p3=applicationContext.getBean(PrototypeBean.class);

        Map<String,String> result=new LinkedHashMap<>();
        result.put("instance_1",p1.getInstanceId());
        result.put("instance_2",p2.getInstanceId());
        result.put("instance_3",p3.getInstanceId());
        result.put("allSame? prototype",String.valueOf(!p1.getInstanceId().equals(p2.getInstanceId())&&!p2.getInstanceId().equals(p3.getInstanceId())));
        return result;

    }

}
