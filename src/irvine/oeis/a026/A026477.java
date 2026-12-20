package irvine.oeis.a026;

import java.util.HashSet;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A026477 a(1) = 1, a(2) = 2, a(3) = 3; and for n &gt; 3, a(n) = smallest number &gt; a(n-1) and not of the form a(i)*a(j)*a(k) for 1 &lt;= i &lt; j &lt; k &lt; n.
 * @author Sean A. Irvine
 */
public class A026477 extends Sequence1 {

  private final HashSet<Z> mSeen = new HashSet<>();
  private Z mN = Z.ZERO;

  private boolean forbidden(final Z n) {
    for (final Z u : Jaguar.factor(n).divisors()) {
      if (mSeen.contains(u)) {
        final Z rest = n.divide(u);
        for (final Z v : Jaguar.factor(rest).divisors()) {
          if (v.compareTo(u) > 0 && mSeen.contains(v)) {
            final Z w = rest.divide(v);
            if (w.compareTo(v) > 0 && mSeen.contains(w)) {
              return true;
            }
          }
        }
      }
    }
    return false;
  }

  @Override
  public Z next() {
    do {
      mN = mN.add(1);
    } while (forbidden(mN));
    mSeen.add(mN);
    return mN;
  }
}
