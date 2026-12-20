package irvine.oeis.a003;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A003024 Number of acyclic digraphs (or DAGs) with n labeled nodes.
 * @author Sean A. Irvine
 */
public class A003024 extends CachedSequence {

  /** Construct the sequence. */
  public A003024() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z s = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      s = s.signedAdd((k & 1) == 1, Binomial.binomial(n, k).shiftLeft((long) k * (n - k)).multiply(a(n - k)));
    }
    return s;
  }
}
