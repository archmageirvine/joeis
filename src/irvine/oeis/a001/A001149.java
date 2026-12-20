package irvine.oeis.a001;

import java.util.ArrayList;
import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A001149 A self-generating sequence: a(1)=1, a(2)=2, a(n+1) chosen so that a(n+1)-a(n-1) is the first number not obtainable as a(j)-a(i) for 1&lt;=i&lt;j&lt;=n.
 * @author Sean A. Irvine
 */
public class A001149 extends Sequence1 {

  private final ArrayList<Z> mTerms = new ArrayList<>();
  private final HashSet<Z> mDiffs = new HashSet<>();
  private Z mLeast = Z.ONE;

  @Override
  public Z next() {
    while (mDiffs.remove(mLeast)) {
      mLeast = mLeast.add(1);
    }
    final int n = mTerms.size();
    final Z t = n < 2 ? Z.valueOf(n + 1) : mTerms.get(n - 2).add(mLeast);
    for (final Z z : mTerms) {
      final Z d = t.subtract(z);
      if (d.compareTo(mLeast) >= 0) {
        mDiffs.add(d);
      }
    }
    mTerms.add(t);
    return t;
  }
}
