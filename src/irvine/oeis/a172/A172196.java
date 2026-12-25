package irvine.oeis.a172;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A172196 Triangle T(n, k, q) = 1 + abs(c(n,q) - c(k,q))*abs(c(n,q) - c(n-k, q)), where c(n,q) = Product_{j=1..n} (1 - q^j) and q = 2, read by rows.
 * @author Gregory Morse
 */
public class A172196 extends BoundedLambdaTable {

  private static Z qProduct(final int n) {
    Z c = Z.ONE;
    for (int j = 1; j <= n; ++j) {
      c = c.multiply(Z.ONE.subtract(Z.ONE.shiftLeft(j)));
    }
    return c;
  }

  /** Construct the sequence. */
  public A172196() {
    super(0, 0, 1, 0, n -> n, (n, k) -> {
      final Z c = qProduct(n);
      return c.subtract(qProduct(k)).abs().multiply(c.subtract(qProduct(n - k)).abs()).add(1);
    });
  }
}
