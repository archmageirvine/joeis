package irvine.oeis.a052;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.memory.MemorySequence;

/**
 * A052253 Triangle T(n,k) (n &gt;= 1, k &gt;= 1) giving filtration of bigrading of Hopf algebra of rooted trees.
 * @author Gregory Morse
 */
public class A052253 extends Sequence0 {

  private final MemorySequence mH = MemorySequence.cachedSequence(new A052250());
  private int mN = 1;
  private int mK = 0;

  @Override
  public Z next() {
    if (++mK >= mN) {
      ++mN;
      mK = 1;
    }
    // Broadhurst and Kreimer, Eq. (35). The final zero of each weight is omitted.
    Z sum = Z.ZERO;
    for (int d = 1; d <= mK; ++d) {
      if (mK % d == 0 && mN % d == 0) {
        final int n = mN / d;
        sum = sum.add(mH.a(n * (n - 1) / 2 + mK / d - 1).multiply(Functions.MOBIUS.i(d)));
      }
    }
    return sum.divide(mK);
  }
}
