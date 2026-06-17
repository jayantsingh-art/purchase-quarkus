package com.example.controller;

import com.example.service.PurchaseService;
import com.example.service.exception.InsufficientFundsException;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/purchase")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PurchaseController {

    @Inject
    PurchaseService purchaseService;

    @POST
    @Path("/{customerId}/{productId}")
    public Response purchaseProduct(@PathParam("customerId") Long customerId,
                                    @PathParam("productId") Long productId) {
        try {
            purchaseService.purchaseProduct(customerId, productId);
            return Response.ok("Purchase successful").build();
        } catch (InsufficientFundsException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                .entity(e.getMessage()).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("An error occurred").build();
        }
    }
}