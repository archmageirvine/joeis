package irvine.oeis.a061;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A061984 a(n) = 1 + a(floor(n/2)) + a(floor(n/3)) with a(0) = 0.
 * @author Sean A. Irvine
 */
public class A061984 extends CachedSequence {

  /** Construct the sequence. */
  public A061984() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    return n == 0 ? Z.ZERO : a(n / 2).add(a(n / 3)).add(1);
  }
}
