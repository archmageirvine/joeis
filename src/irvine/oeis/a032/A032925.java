package irvine.oeis.a032;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A032925 Numbers whose set of base-4 digits is a subset of {1,2}.
 * @author Sean A. Irvine
 */
public class A032925 extends CachedSequence {

  /** Construct the sequence. */
  public A032925() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ZERO;
    }
    return (n & 1) == 0
      ? a(n / 2 - 1).multiply(4).add(2)
      : a((n - 1) / 2).multiply(4).add(1);
  }
}
