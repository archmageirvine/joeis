package irvine.oeis.a033;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A033639 Base-2 digital convolution sequence.
 * @author Sean A. Irvine
 */
public class A033639 extends CachedSequence {

  protected int base() {
    return 2;
  }

  /** Construct the sequence. */
  public A033639() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    int m = n;
    Z sum = Z.ZERO;
    while (n != 0) {
      final int n1 = --m;
      sum = sum.add(a(n1).multiply(n % base()));
      n /= base();
    }
    return sum;
  }
}
