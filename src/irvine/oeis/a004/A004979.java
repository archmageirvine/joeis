package irvine.oeis.a004;

import java.util.ArrayList;
import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A004979 a(n)=least number m such that m-a(n-1)&lt;&gt;a(j)-a(k) for all j,k less than m; a(1)=1, a(2)=3.
 * @author Sean A. Irvine
 */
public class A004979 extends Sequence1 {

  private final ArrayList<Z> mTerms = new ArrayList<>();
  private final HashSet<Z> mSeenDiff = new HashSet<>();
  private Z mLeast = Z.ONE;

  protected Z a2() {
    return Z.THREE;
  }

  @Override
  public Z next() {
    while (mSeenDiff.remove(mLeast)) {
      mLeast = mLeast.add(1);
    }
    final int n = mTerms.size();
    final Z t = n == 0 ? Z.ONE : n == 1 ? a2() : mTerms.get(n - 1).add(mLeast);
    for (final Z a : mTerms) {
      mSeenDiff.add(t.subtract(a));
    }
    mTerms.add(t);
    return t;
  }
}
