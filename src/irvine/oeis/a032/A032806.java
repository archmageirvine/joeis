package irvine.oeis.a032;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A032806 Numbers whose set of base-6 digits is {2,3}.
 * @author Sean A. Irvine
 */
public class A032806 extends CachedSequence {

  /** Construct the sequence. */
  public A032806() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ZERO;
    }
    return (n & 1) == 0
      ? a(n / 2 - 1).multiply(6).add(3)
      : a((n - 1) / 2).multiply(6).add(2);
  }
}
