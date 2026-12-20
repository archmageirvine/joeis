package irvine.oeis.a032;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A032917 Numbers having only digits 1 and 3 in their decimal representation.
 * @author Sean A. Irvine
 */
public class A032917 extends CachedSequence {

  /** Construct the sequence. */
  public A032917() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ZERO;
    }
    return (n & 1) == 0
      ? a(n / 2 - 1).multiply(10).add(3)
      : a((n - 1) / 2).multiply(10).add(1);
  }
}
