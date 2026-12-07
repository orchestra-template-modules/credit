package com.sample


import ir.moke.microfox.api.http.annotation.Path
import ir.moke.orchestra.api.ModuleLogger
import ir.moke.orchestra.api.annotation.Rest

@Rest
@Path("/api")
class CreditResources {
    private static final ModuleLogger logger = ModuleLogger.getLogger(CreditResources)

    @Path("/credit")
    static void credit() {
        logger.info("Credit service called")
    }
}
