package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A005256 Number of weighted voting procedures.
 * @author Sean A. Irvine
 */
public class A005256 extends CachedSequence {

  /** Construct the sequence. */
  public A005256() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ZERO;
    }
    if (n == 1) {
      return Z.ONE;
    }
    if (n == 2) {
      return Z.THREE;
    }
    return a(n - 1).multiply2().subtract(a((n - 3) / 2));
  }
}
