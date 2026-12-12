package irvine.oeis.a339;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000005;
import java.util.HashMap;
import java.util.Map;

/**
 * A339514 Number of subsets of {1..n} whose elements have the same number of divisors.
 * @author Gregory Morse
 */
public class A339514 extends Sequence0 {

  private final A000005 mTau = new A000005();
  private final Map<Z, Integer> mCounts = new HashMap<>();
  private Z mSum = null;

  @Override
  public Z next() {
    if (mSum == null) {
      mSum = Z.ONE;
    } else {
      mSum = mSum.add(Z.ONE.shiftLeft(mCounts.merge(mTau.next(), 1, Integer::sum) - 1));
    }
    return mSum;
  }
}
