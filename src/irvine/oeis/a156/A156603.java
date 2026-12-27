package irvine.oeis.a156;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A156603 Square array T(n, k) = Product_{j=1..n} p(j, k+1), p(n, x) = Sum_{j=0..n} (-1)^j*A053122(n, j)*x^j, and T(n, 0) = n!, read by antidiagonals.
 * @author Gregory Morse
 */
public class A156603 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A156603() {
    super(0, 0, 0, -1, (n, k) -> {
      if (k == 0) {
        return Functions.FACTORIAL.z(n);
      }
      Z a = Z.ZERO;
      Z b = Z.ONE;
      Z product = Z.ONE;
      for (int j = 0; j < n; ++j) {
        product = product.multiply(b);
        final Z next = b.multiply(1 - k).subtract(a);
        a = b;
        b = next;
      }
      return product;
    });
  }
}
