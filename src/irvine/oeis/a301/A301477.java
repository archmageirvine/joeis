package irvine.oeis.a301;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A301477 T(n,k) = Sum_{j=0..n-k} H(n,j)*2^k with H(n,k) = binomial(n,k)* hypergeom([-k/2, 1/2-k/2], [2-k+n], 4), for 0 &lt;= k &lt;= n, triangle read by rows.
 * @author Gregory Morse
 */
public class A301477 extends LambdaTriangle {

  /** Construct the sequence. */
  public A301477() {
    super(0, (n, k) -> {
      Z sum = Z.ZERO;
      for (int j = 0; j <= n - k; ++j) {
        for (int m = 0; m <= j / 2; ++m) {
          // Term m of the terminating hypergeometric polynomial times binomial(n, j).
          sum = sum.add(Functions.BINOMIAL.z(n, m).multiply(Functions.BINOMIAL.z(n - m, j - 2 * m))
            .multiply(n - j + 1).divide(n - j + m + 1));
        }
      }
      return sum.shiftLeft(k);
    });
  }
}
