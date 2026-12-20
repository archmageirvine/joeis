package irvine.oeis.a051;

import java.util.LinkedHashSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A051484 a(n) is the next natural number (besides 1) which is not congruent to a(i) mod a(j) for any i &lt; j &lt; n.
 * @author Sean A. Irvine
 */
public class A051484 extends Sequence1 {

  private final LinkedHashSet<Z> mTerms = new LinkedHashSet<>();
  private Z mN = Z.ONE;

  private boolean forbidden(final Z n) {
    for (final Z t : mTerms) {
      final Z r = n.mod(t);
      if (r.isZero() || mTerms.contains(r)) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    if (Z.ONE.equals(mN)) {
      mN = Z.TWO;
      return Z.ZERO;
    }
    while (forbidden(mN)) {
      mN = mN.add(1);
    }
    final Z t = mN;
    mTerms.add(t);
    mN = mN.add(1);
    return t;
  }
}
