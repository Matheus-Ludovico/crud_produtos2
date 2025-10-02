package com.example.controller;

import com.example.dto.ProductRequestDTO;
import com.example.dto.ProductResponseDTO;
import com.example.service.ProductService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponses;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.List;

@Path("/produtos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Produtos", description = "API para gerenciamento de produtos")
public class ProductController {

    @Inject
    ProductService productService;

    @GET
    @RolesAllowed({"admin", "user"})
    @Operation(summary = "Listar produtos", description = "Retorna uma lista de todos os produtos ou filtra por nome")
    @APIResponses({
        @APIResponse(responseCode = "200", description = "Lista de produtos retornada com sucesso",
                content = @Content(schema = @Schema(implementation = ProductResponseDTO.class)))
    })
    public Response getAllProducts(
            @Parameter(description = "Nome do produto para filtrar (opcional)")
            @QueryParam("nome") String nome) {
        List<ProductResponseDTO> products;

        if (nome != null && !nome.trim().isEmpty()) {
            products = productService.findProductsByNome(nome.trim());
        } else {
            products = productService.getAllProducts();
        }

        return Response.ok(products).build();
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({"admin", "user"})
    @Operation(summary = "Buscar produto por ID", description = "Retorna um produto específico pelo seu ID")
    @APIResponses({
        @APIResponse(responseCode = "200", description = "Produto encontrado com sucesso",
                content = @Content(schema = @Schema(implementation = ProductResponseDTO.class))),
        @APIResponse(responseCode = "404", description = "Produto não encontrado")
    })
    public Response getProductById(
            @Parameter(description = "ID do produto", required = true)
            @PathParam("id") Long id) {
        ProductResponseDTO product = productService.getProductById(id);
        return Response.ok(product).build();
    }

    @POST
    @RolesAllowed("admin")
    @Operation(summary = "Criar produto", description = "Cria um novo produto")
    @APIResponses({
        @APIResponse(responseCode = "201", description = "Produto criado com sucesso",
                content = @Content(schema = @Schema(implementation = ProductResponseDTO.class))),
        @APIResponse(responseCode = "400", description = "Dados de entrada inválidos")
    })
    public Response createProduct(
            @Parameter(description = "Dados do produto a ser criado", required = true)
            @Valid ProductRequestDTO requestDTO) {
        ProductResponseDTO createdProduct = productService.createProduct(requestDTO);
        return Response.status(Response.Status.CREATED).entity(createdProduct).build();
    }

    @PUT
    @Path("/{id}")
    @RolesAllowed("admin")
    @Operation(summary = "Atualizar produto", description = "Atualiza um produto existente")
    @APIResponses({
        @APIResponse(responseCode = "200", description = "Produto atualizado com sucesso",
                content = @Content(schema = @Schema(implementation = ProductResponseDTO.class))),
        @APIResponse(responseCode = "400", description = "Dados de entrada inválidos"),
        @APIResponse(responseCode = "404", description = "Produto não encontrado")
    })
    public Response updateProduct(
            @Parameter(description = "ID do produto", required = true)
            @PathParam("id") Long id,
            @Parameter(description = "Dados atualizados do produto", required = true)
            @Valid ProductRequestDTO requestDTO) {
        ProductResponseDTO updatedProduct = productService.updateProduct(id, requestDTO);
        return Response.ok(updatedProduct).build();
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed("admin")
    @Operation(summary = "Excluir produto", description = "Remove um produto do sistema")
    @APIResponses({
        @APIResponse(responseCode = "204", description = "Produto excluído com sucesso"),
        @APIResponse(responseCode = "404", description = "Produto não encontrado")
    })
    public Response deleteProduct(
            @Parameter(description = "ID do produto", required = true)
            @PathParam("id") Long id) {
        productService.deleteProduct(id);
        return Response.noContent().build();
    }
}