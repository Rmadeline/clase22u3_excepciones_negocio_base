import java.util.Locale;

public class ValidadorPedido {

    // TODO 2: Aplicar validaciones defensivas y lanzar las excepciones correspondientes:
    // - producto nulo o vacio -> DatosPedidoInvalidosException("producto", ...)
    // - cantidad <= 0 -> DatosPedidoInvalidosException("cantidad", ...)
    // - precioUnitario <= 0 -> DatosPedidoInvalidosException("precioUnitario", ...)
    // - cantidad > stockDisponible -> StockInsuficienteException(producto, stockDisponible, cantidad)
    // Si todo es valido, devolver el resumen con el total formateado (Locale.US).
    public String confirmar(String producto, int cantidad, double precioUnitario, int stockDisponible)
            throws NegocioException {
        if (producto == null || producto.trim().isEmpty()) {
            throw new DatosPedidoInvalidosException("producto", "El producto es obligatorio.");
        }
        if (cantidad <= 0) {
            throw new DatosPedidoInvalidosException("cantidad", "La cantidad debe ser mayor que 0.");
        }
        if (precioUnitario <= 0) {
            throw new DatosPedidoInvalidosException("precioUnitario", "El precio unitario debe ser mayor que 0.");
        }
        if (cantidad > stockDisponible) {
            throw new StockInsuficienteException(producto.trim(), stockDisponible, cantidad);
        }

        double total = cantidad * precioUnitario;
        return String.format(Locale.US, "Pedido confirmado: %s x%d (%.2f)", producto.trim(), cantidad, total);
    }
}
```[cite: 19]

Para subir el **TODO 2** (en esa misma rama `feat/issue-2-todo2-validador-pedido`):
```powershell
git add src/ValidadorPedido.java
git commit -m "feat: implementar TODO 2 en ValidadorPedido (Closes #2)"
git push -u origin feat/issue-2-todo2-validador-pedido
