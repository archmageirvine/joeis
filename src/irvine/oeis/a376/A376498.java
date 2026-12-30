package irvine.oeis.a376;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A376498 Array read by ascending antidiagonals: A(n, k) = 2^k*Sum_{j=1..n} cos((2*j - 1)*Pi/(2*n + 1))^k.
 * @author Gregory Morse
 */
public class A376498 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A376498() {
    super(0, 0, 0, 1, (n, k) -> {
      // Sum over all (2n+1)-st roots of -1, then remove -1 and pair conjugates.
      final long m = 2L * n + 1;
      Z sum = Z.ZERO;
      for (int j = 0; j <= k; ++j) {
        final long d = k - 2L * j;
        if (d % m == 0) {
          sum = sum.signedAdd((d & 1) == 0, Functions.BINOMIAL.z(k, j));
        }
      }
      return sum.multiply(m).subtract(Z.valueOf(-2).pow(k)).divide2();
    });
  }
}
