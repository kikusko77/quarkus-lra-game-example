package com.xkuric.client;

import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@RegisterRestClient(baseUri = "http://localhost:8082")
@Path("/icerink")
public interface IceRinkClient {

    @POST
    @Path("/book")
    void bookIceRink(String id);
}
