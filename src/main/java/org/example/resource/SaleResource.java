package org.example.resource;

import org.example.model.Sale;
import org.example.service.SaleService;
import javax.ws.rs.*;
import javax.ws.rs.core.*;
import java.util.List;

@Path("/sales")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SaleResource {
    private SaleService saleService = SaleService.getInstance();

    @GET
    public List<Sale> getSales() { return saleService.getAllSales(); } [cite: 98]

    @GET
    @Path("/{id}")
    public Response getSale(@PathParam("id") Long id) {
        Sale sale = saleService.getSaleById(id);
        return (sale != null) ? Response.ok(sale).build() : Response.status(404).build();
    } [cite: 99]

    @POST
    public Response addSale(Sale sale) {
        return Response.status(201).entity(saleService.addSale(sale)).build();
    } [cite: 100]

    @PUT
    @Path("/{id}")
    public Response updateSale(@PathParam("id") Long id, Sale sale) {
        Sale updated = saleService.updateSale(id, sale);
        return (updated != null) ? Response.ok(updated).build() : Response.status(404).build();
    } [cite: 101]

    @DELETE
    @Path("/{id}")
    public Response deleteSale(@PathParam("id") Long id) {
        return saleService.deleteSale(id) ? Response.noContent().build() : Response.status(404).build();
    } [cite: 102]

    @GET
    @Path("/count")
    public Response getCount() {
        return Response.ok("{\"count\":" + saleService.countSales() + "}").build();
    } [cite: 103, 104]
}