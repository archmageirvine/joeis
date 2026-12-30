package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A402332 Triangle read by rows: T(n,k) = number of standard shifted Young tableaux with k rows containing n, n-1, ..., n-k+1 entries.
 * @author Gregory Morse
 */
public class A402332 extends LambdaTriangle {

  /** Construct the sequence. */
  public A402332() {
    super(1, 1, 1, (n, k) -> {
      // Shifted hook formula for the strict partition (n, n-1, ..., n-k+1).
      Z num = Functions.FACTORIAL.z(k * (2L * n - k + 1) / 2);
      Z den = Z.ONE;
      for (int i = 0; i < k; ++i) {
        den = den.multiply(Functions.FACTORIAL.z(n - i));
        for (int j = 0; j < i; ++j) {
          num = num.multiply(i - j);
          den = den.multiply(2L * n - i - j);
        }
      }
      return num.divide(den);
    });
  }
}
