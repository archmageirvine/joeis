package irvine.oeis.a288;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.base.DyckPathPeakLevels;

/**
 * A288390 Number of Dyck paths of semilength n such that the number of peaks in each positive level is a term of this sequence.
 * @author Gregory Morse
 */
public class A288390 extends Sequence0 {

  // Bootstrap with 1 (the empty path) and 2 (attained at n = 3).
  // From n = 4 onwards a(n) > n: a(4) = 5, a(5) = 11 and a(n) >= 2*a(n-2)
  // by adding a new root with the old tree and one leaf in either order.
  private final Set<Z> mValues = new HashSet<>(Set.of(Z.ONE, Z.TWO));
  private final DyckPathPeakLevels mCounter = new DyckPathPeakLevels(1, k -> mValues.contains(Z.valueOf(k)));
  private int mN = -1;

  @Override
  public Z next() {
    final Z res = mCounter.count(++mN);
    mValues.add(res);
    return res;
  }
}
