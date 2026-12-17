package irvine.oeis.a006;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A006998 Partitioning integers to avoid arithmetic progressions of length 3.
 * @author Sean A. Irvine
 */
public class A006998 extends CachedSequence {

  /** Construct the sequence. */
  public A006998() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 2) {
      return Z.valueOf(n);
    }
    return a(2L * n / 3).add(a((2L * n + 1) / 3));
  }
}
