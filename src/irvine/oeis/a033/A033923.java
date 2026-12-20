package irvine.oeis.a033;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A033923 Base 3 digital convolution sequence.
 * @author Sean A. Irvine
 */
public class A033923 extends CachedSequence {

  protected int base() {
    return 3;
  }

  /** Construct the sequence. */
  public A033923() {
    this(1);
  }

  A033923(final int offset) {
    super(offset);
  }

  @Override
  protected Z compute(final Z index) {
    int n = index.intValueExact() - getOffset();
    if (n == 0) {
      return Z.ONE;
    }
    Z c = Z.ZERO;
    int t = 0;
    while (n != 0) {
      c = c.add(a(t + getOffset()).multiply(n % base()));
      ++t;
      n /= base();
    }
    return c;
  }
}
