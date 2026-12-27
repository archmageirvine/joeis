package irvine.oeis.a360;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A360072 Number of pairs of positive integers (k,i) such that k &gt;= i and there exists an integer partition of n of length k with i distinct parts.
 * @author Gregory Morse
 */
public class A360072 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    // One distinct part requires k | n. Otherwise increase the largest part freely.
    Z sum = Functions.SIGMA0.z(mN);
    for (long d = 2; d * (d + 1) / 2 <= mN; ++d) {
      sum = sum.add(mN - d * (d + 1) / 2 + 1);
    }
    return sum;
  }
}
