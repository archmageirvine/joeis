package irvine.oeis.a048;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A048967 Number of even entries in row n of Pascal's triangle (A007318).
 * @author Sean A. Irvine
 */
public class A048967 extends CachedSequence {

  /** Construct the sequence. */
  public A048967() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ZERO;
    }
    return (n & 1) == 0 ? a(n / 2).add(n / 2) : a(n / 2).multiply2();
  }
}
