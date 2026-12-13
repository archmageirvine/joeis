package irvine.oeis.a301;

import irvine.math.z.Z;
import irvine.oeis.DivisorCountCache;
import irvine.oeis.Sequence0;

/**
 * A301331 Number of compositions (ordered partitions) of n into parts having the same number of divisors as n.
 * @author Gregory Morse
 */
public class A301331 extends Sequence0 {

  private final DivisorCountCache mTau = new DivisorCountCache();
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final int target = mTau.count(mN);
    final Z[] count = new Z[mN + 1];
    count[0] = Z.ONE;
    for (int sum = 1; sum <= mN; ++sum) {
      Z term = Z.ZERO;
      for (int k = 1; k <= sum; ++k) {
        if (mTau.count(k) == target) {
          term = term.add(count[sum - k]);
        }
      }
      count[sum] = term;
    }
    return count[mN];
  }
}
