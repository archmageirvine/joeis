package irvine.oeis.a033;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A033922 Base-2 digital convolution sequence.
 * @author Sean A. Irvine
 */
public class A033922 extends CachedSequence {

  /** Construct the sequence. */
  public A033922() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    if (index.isZero()) {
      return Z.ONE;
    }
    Z c = Z.ZERO;
    int t = 0;
    int n = index.intValueExact();
    while (n != 0) {
      if ((n & 1) == 1) {
        c = c.add(a(t));
      }
      ++t;
      n /= 2;
    }
    return c;
  }
}
