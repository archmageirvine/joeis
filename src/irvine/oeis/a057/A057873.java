package irvine.oeis.a057;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A057873 a(1) = 1; a(n+1) = sum of terms in continued fraction for sum{k=1 to n}[a(n+1-k)/a(k)].
 * @author Sean A. Irvine
 */
public class A057873 extends CachedSequence {

  /** Construct the sequence. */
  public A057873() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 1) {
      return Z.ONE;
    } else {
      Q sum = Q.ZERO;
      for (int k = 1; k < n; ++k) {
        sum = sum.add(new Q(a(n - k), a(k)));
      }
      Q p0 = sum;
      Q p1 = Q.ONE;
      Z s = Z.ZERO;
      while (!p1.isZero()) {
        final Z a = p0.divide(p1).floor();
        s = s.add(a);
        final Q t = p0.subtract(p1.multiply(a));
        p0 = p1;
        p1 = t;
      }
      return s;
    }
  }
}
