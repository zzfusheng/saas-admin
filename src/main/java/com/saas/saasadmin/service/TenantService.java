package com.saas.saasadmin.service;

import com.saas.saasadmin.entity.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TenantService extends JpaRepository<Tenant,Long> {
}
