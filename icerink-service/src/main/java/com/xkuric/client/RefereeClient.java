package com.xkuric.client;

import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@RegisterRestClient(baseUri = "http://localhost:8083")
@Path("/referee")
public interface RefereeClient {

    @POST
    @Path("/book")
    void bookReferee(String id);
}
