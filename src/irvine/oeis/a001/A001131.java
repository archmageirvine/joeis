package irvine.oeis.a001;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A001131 Number of red-black rooted trees with n-1 internal nodes.
 * @author Sean A. Irvine
 */
public class A001131 extends CachedSequence {

  /** Construct the sequence. */
  public A001131() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    switch (n) {
    case 0:
      return Z.ZERO;
    case 1:
      return Z.ONE;
    case 2:
      return Z.TWO;
    default:
      Z t = Z.ZERO;
      for (int m = (n + 3) / 4; m <= n / 2; ++m) {
        t = t.add(Binomial.binomial(2L * m, n - 2L * m).multiply(a(m)));
      }
      return t;
    }
  }
}

