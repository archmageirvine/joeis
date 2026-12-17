package irvine.oeis.a038;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A038750 A variant of the recurrence for A001190.
 * @author Sean A. Irvine
 */
public class A038750 extends CachedSequence {

  /** Construct the sequence. */
  public A038750() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ZERO;
    } else if (n < 4) {
      return Z.ONE;
    } else if ((n & 1) == 0) {
      Z s = a(n / 2).multiply(a(n / 2).add(1)).divide2();
      for (int k = 1, j = n - 1; k < n / 2; ++k, --j) {
        s = s.add(a(k).multiply(a(j)));
      }
      return s;
    } else {
      Z s = Z.ZERO;
      for (int k = 1, j = n - 1; k < (n - 1) / 2; ++k, --j) {
        s = s.add(a(k).multiply(a(j)));
      }
      return s;
    }
  }
}
