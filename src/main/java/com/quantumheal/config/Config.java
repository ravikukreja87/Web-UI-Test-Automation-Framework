package com.quantumheal.config;

import org.aeonbits.owner.Config.LoadPolicy;
import org.aeonbits.owner.Config.LoadType;
import org.aeonbits.owner.Config.Sources;
import org.aeonbits.owner.Mutable;

//@LoadPolicy(LoadPolicy.MERGE)
@Sources({
        "classpath:config.properties",
        "classpath:application-${env}.yml"
})
public interface Config extends Mutable {
    @Key("browser")
    @DefaultValue("chrome")
    String browser();

    @Key("env")
    @DefaultValue("qa")
    String env();

    @Key("headless")
    @DefaultValue("false")
    boolean headless();

    @Key("base.url")
    String baseUrl();

    @Key("email.enabled")
    @DefaultValue("false")
    boolean emailEnabled();

    @Key("email.to")
    String emailTo();
}