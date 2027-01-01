package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A177350 Irregular triangle read by rows: T(n, k) = Sum_{m=1..floor(n/2)+1} binomial(n - (m + k), m + k).
 * @author Gregory Morse
 */
public class A177350 extends Sequence0 {

  private int mN = 0;
  private int mK = -1;

  @Override
  public Z next() {
    if (++mK > mN / 2) {
      ++mN;
      mK = -(mN / 2);
    }
    Z sum = Z.ZERO;
    for (int j = Math.max(0, mK + 1); j <= mN / 2 + 1 + mK; ++j) {
      sum = sum.add(Functions.BINOMIAL.z(mN - j, j));
    }
    return sum;
  }
}
