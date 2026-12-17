package irvine.oeis.a058;

import irvine.math.ContinuedFractionUtils;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A058081 a(1) = 1; a(n+1) = sum of terms in continued fraction for the sum of the continued fractions, [a(1); a(2), a(3),...,a(n-1),a(n)] and [a(n); a(n-1), a(n-2),...,a(2), a(1)].
 * @author Sean A. Irvine
 */
public class A058081 extends CachedSequence {

  /** Construct the sequence. */
  public A058081() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() - 1;
    if (n == 0) {
      return Z.ONE;
    }
    Q a = new Q(a(1));
    Q b = new Q(a(n));
    for (int k = 1; k < n; ++k) {
      a = a.reciprocal().add(a(k + 1));
      b = b.reciprocal().add(a(n - k));
    }
    return ContinuedFractionUtils.continuedFractionSum(a.add(b));
  }
}
