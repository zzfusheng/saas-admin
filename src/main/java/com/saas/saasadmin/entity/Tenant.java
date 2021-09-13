package com.saas.saasadmin.entity;


import lombok.Data;

import javax.persistence.*;

@Entity
@Table(name = "tenant")
@Data
public class Tenant {
    @Id
    //自增
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name = "id",length = 32)
    private Long id;

    @Column(name = "account",length = 30)
    private String account;

    @Column(name = "token",length = 32)
    private String token;

    @Column(name = "url",length = 125)
    private String url;

    @Column(name = "data_base",length = 30)
    private String database;

    @Column(name = "username",length = 30)
    private String username;

    @Column(name = "password",length = 32)
    private String password;

    @Column(name = "domain_name",length = 64)
    private String domainName;

}
