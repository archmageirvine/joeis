package irvine.oeis.a152;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A152074 Rows sums of triangle A152072.
 * @author Gregory Morse
 */
public class A152074 extends LambdaSequence {

  /** Construct the sequence. */
  public A152074() {
    super(1, n -> {
      Z sum = Z.ZERO;
      for (long k = 1; k <= n; ++k) {
        // An optimal partition has parts differing by at most one.
        final long q = n / k;
        final long r = n % k;
        sum = sum.add(Z.valueOf(q).pow(k - r).multiply(Z.valueOf(q + 1).pow(r)));
      }
      return sum;
    });
  }
}
