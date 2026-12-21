package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A176665 Triangle of polynomial coefficients of p(x,n) = Sum_{k=0..n} (k + 1)^n * k! * binomial(x, k), read by rows.
 * @author Gregory Morse
 */
public class A176665 extends LambdaTriangle {

  A176665(final int m) {
    super(0, (n, k) -> {
      Z sum = Z.ZERO;
      for (int j = k; j <= n; ++j) {
        sum = sum.add(Functions.STIRLING1.z(j, k).multiply(Z.valueOf((long) m * j + 1).pow(n)));
      }
      return sum;
    });
  }

  /** Construct the sequence. */
  public A176665() {
    this(1);
  }
}
