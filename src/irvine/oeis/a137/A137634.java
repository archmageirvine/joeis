package irvine.oeis.a137;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A137634 Square array where T(n,k) = Sum_{j=0..k} C(n+2*j,j)*C(n+2*j,k-j), read by antidiagonals.
 * @author Gregory Morse
 */
public class A137634 extends LambdaArray {

  /** Construct the sequence. */
  public A137634() {
    super(0, 0, 0, 1, (n, k) -> {
      Z sum = Z.ZERO;
      for (int j = 0; j <= k; ++j) {
        sum = sum.add(Functions.BINOMIAL.z(n + 2L * j, j).multiply(Functions.BINOMIAL.z(n + 2L * j, k - j)));
      }
      return sum;
    });
  }
}
