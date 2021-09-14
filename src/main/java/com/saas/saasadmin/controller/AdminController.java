package com.saas.saasadmin.controller;

import com.saas.saasadmin.entity.Tenant;
import com.saas.saasadmin.service.TenantService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/common/")
public class AdminController {
    @Autowired
    TenantService tenantService;

    @RequestMapping("/test")
    public boolean register(@RequestBody  Tenant tenant){
        log.info("测试"+tenant.getAccount());
        tenant.setUrl("jdbc:mysql://127.0.0.1:3306/");
        tenant.setDatabase("saas_tenant"+tenant.getAccount());
        tenant.setUsername("root");
        tenant.setPassword("root");
        tenant = tenantService.save(tenant);
        return  true;

    }
}
