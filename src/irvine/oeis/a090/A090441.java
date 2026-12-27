package irvine.oeis.a090;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A090441 Triangle read by rows: T(n, k) = k!^(n - k)*Product_{j=0..n-k-1} binomial(k + j, j).
 * @author Gregory Morse
 */
public class A090441 extends LambdaTriangle {

  /** Construct the sequence. */
  public A090441() {
    super(0, (n, k) -> {
      Z product = Z.ONE;
      for (int j = 0; j < n - k; ++j) {
        product = product.multiply(Functions.FALLING_FACTORIAL.z(k + j, k));
      }
      return product;
    });
  }
}
