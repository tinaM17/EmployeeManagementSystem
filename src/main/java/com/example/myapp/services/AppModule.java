package com.example.myapp.services;

import com.example.myapp.session.LoginSession;
import org.apache.tapestry5.SymbolConstants;
import org.apache.tapestry5.commons.MappedConfiguration;
import org.apache.tapestry5.commons.OrderedConfiguration;
import org.apache.tapestry5.http.services.*;
import org.apache.tapestry5.ioc.ServiceBinder;
import org.apache.tapestry5.ioc.annotations.Contribute;
import org.apache.tapestry5.ioc.annotations.ImportModule;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.apache.tapestry5.ioc.services.ApplicationDefaults;
import org.apache.tapestry5.ioc.services.SymbolProvider;
import org.apache.tapestry5.modules.Bootstrap4Module;
import org.apache.tapestry5.upload.services.UploadSymbols;
import org.slf4j.Logger;


import com.example.myapp.dao.EmployeeDao;
import com.example.myapp.dao.EmployeeDaoImpl;

import java.io.IOException;

@ImportModule(Bootstrap4Module.class)
public class AppModule {

    public static void bind(ServiceBinder binder) {

        // Services
        binder.bind(LoginService.class, LoginServiceImpl.class);
        binder.bind(EmployeeService.class, EmployeeServiceImpl.class);
        binder.bind(SecurityService.class, SecurityServiceImpl.class);


        // DAOs
        binder.bind(EmployeeDao.class, EmployeeDaoImpl.class);
        binder.bind(LoginSession.class);

    }

    /** Tapestry application-level configuration */
//    public static void contributeApplicationDefaults(MappedConfiguration<String, Object> config) {
//
//        // REQUIRED security token
//        config.override(SymbolConstants.HMAC_PASSPHRASE, "very-secure-key-change-this");
//
//        // Locale
//        config.override(SymbolConstants.SUPPORTED_LOCALES, "en");
//
//        // Do NOT override application-version → it no longer exists in Tapestry 5.9
//        config.override(SymbolConstants.PRODUCTION_MODE, false);
//    }

    /** Optional debug filter */
    public RequestFilter buildTimingFilter(final Logger logger) {
        return (request, response, handler) -> {
            long start = System.currentTimeMillis();
            try {
                return handler.service(request, response);
            } finally {
                logger.info("Request time: {} ms", (System.currentTimeMillis() - start));
            }
        };
    }

    public static void contributeRequestHandler(
            OrderedConfiguration<RequestFilter> config,
            RequestFilter filter) {
        config.add("Timing", filter);
    }

    @Contribute(SymbolProvider.class)
    @ApplicationDefaults
    public static void contributeApplicationDefaults(MappedConfiguration<String, Object> config) {

        // STATIC ABSOLUTE PATH TO UPLOAD DIRECTORY
        String uploadPath = "/Users/tinamajumder/Downloads/myapp/src/main/webapp/uploads";

        config.add(UploadSymbols.REPOSITORY_LOCATION, uploadPath);
        config.add(UploadSymbols.REQUESTSIZE_MAX, 10_000_000); // 10 MB
        config.add(UploadSymbols.FILESIZE_MAX, 10_000_000);    // 10 MB
    }



}
