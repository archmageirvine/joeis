package irvine.oeis.a403;

import java.util.HashSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403342 Number of distinct sums of GCDs of n with two consecutive integers.
 * @author Sean A. Irvine
 */
public class A403342 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    final HashSet<Long> s = new HashSet<>();
    for (long k = 1; k <= mN; ++k) {
      s.add(Functions.GCD.l(k, mN) + Functions.GCD.l(k - 1, mN));
    }
    return Z.valueOf(s.size());
  }
}
