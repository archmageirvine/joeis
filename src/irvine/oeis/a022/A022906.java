package irvine.oeis.a022;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A022906 a(n) = M(n) - m(n) for n &gt;= 2, where M(n) = max{ a(i) + a(n-i): i = 1..n-1 }, m(n) = min{ a(i) + a(n-i): i = 1..n-1 }.
 * @author Sean A. Irvine
 */
public class A022906 extends Sequence1 {

  private final ArrayList<Z> mTerms = new ArrayList<>();
  protected Z mMin = Z.ZERO;
  protected Z mMax = Z.ZERO;

  @Override
  public Z next() {
    final int n = mTerms.size() + 1;
    if (n == 1) {
      mTerms.add(Z.ONE);
      return Z.ONE;
    }
    mMin = mTerms.get(n - 2).add(1);
    mMax = mMin;
    for (int k = 2; k <= n / 2; ++k) {
      final Z t = mTerms.get(k - 1).add(mTerms.get(n - k - 1));
      mMax = mMax.max(t);
      mMin = mMin.min(t);
    }
    final Z t = mMax.subtract(mMin);
    mTerms.add(t);
    return t;
  }
}
