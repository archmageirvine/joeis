package irvine.oeis.a003;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A003160 a(1) = a(2) = 1, a(n) = n - a(a(n-1)) - a(a(n-2)).
 * @author Sean A. Irvine
 */
public class A003160 extends CachedSequence {

  /** Construct the sequence. */
  public A003160() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ZERO;
    }
    if (n < 2) {
      return Z.ONE;
    }
    return Z.valueOf(n).subtract(a(a(n - 1).intValueExact())).subtract(a(a(n - 2).intValueExact()));
  }
}
