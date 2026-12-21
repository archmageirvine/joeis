package irvine.oeis.a399;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A399942 a(1) = 1; for n &gt; 1, a(n) is the least number &gt; a(n-1) such that the radicals (A007947) of the sums a(i) + a(j), 1 &lt;= i &lt;= j &lt;= n, are pairwise distinct.
 * @author Sean A. Irvine
 */
public class A399942 extends CachedSequence {

  private final HashSet<Z> mUsed = new HashSet<>();
  private long mC = 1;

  /** Construct the sequence. */
  public A399942() {
    super(1);
  }

  @Override
  protected Z compute(final Z nn) {
    if (nn.isOne()) {
      mUsed.add(Z.TWO);
      return Z.ONE;
    }
    while (true) {
      ++mC;
      final long n = nn.longValueExact();
      final ArrayList<Z> lst = new ArrayList<>();
      for (long k = 1; k < n; ++k) {
        lst.add(Functions.RAD.z(a(k).add(mC)));
      }
      lst.add(Functions.RAD.z(2 * mC));
      final HashSet<Z> s = new HashSet<>(lst);
      if (s.size() == lst.size() && Collections.disjoint(mUsed, s)) {
        mUsed.addAll(s);
        return Z.valueOf(mC);
      }
    }
  }
}
