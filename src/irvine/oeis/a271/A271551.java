package irvine.oeis.a271;

import irvine.math.z.Z;
import irvine.oeis.HyperoperationSequence;

/**
 * A271551 a(0) = 0, a(n) = a(n-1)[n-1]a(n-1).
 * @author Georg Fischer
 */
public class A271551 extends HyperoperationSequence {

  private static Z diagonal(final long n) {
    Z t = Z.ZERO;
    for (long k = 0; k < n; ++k) {
      final long a = t.longValueExact();
      t = hyper(k, a, a);
    }
    return t;
  }

  /** Construct the sequence. */
  public A271551() {
    super(0, A271551::diagonal);
  }
}
