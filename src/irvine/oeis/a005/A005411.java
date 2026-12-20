package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A005411 Number of non-vanishing Feynman diagrams of order 2n for the electron or the photon propagators in quantum electrodynamics.
 * @author Sean A. Irvine
 */
public class A005411 extends CachedSequence {

  // After Michael Somos

  /** Construct the sequence. */
  public A005411() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z s = Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      s = s.add(a(j - 1).multiply(a(n - j)));
    }
    return s.add(a(n - 1).multiply(2L * n - 2));
  }
}
