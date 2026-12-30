package irvine.oeis.a382;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.a064.A064413;

/**
 * A382708 Number of triples (i,j,k), 1 &lt;= i &lt; j &lt; k &lt;= n such that A064413(i) &lt; A064413(k) &lt; A064413(j).
 * @author Gregory Morse
 */
public class A382708 extends A064413 {

  private final List<Z> mTerms = new ArrayList<>();
  private Z mCount = Z.ZERO;

  @Override
  public Z next() {
    final Z t = super.next();
    long smaller = 0;
    for (final Z u : mTerms) {
      if (u.compareTo(t) < 0) {
        ++smaller;
      } else {
        mCount = mCount.add(smaller);
      }
    }
    mTerms.add(t);
    return mCount;
  }
}
