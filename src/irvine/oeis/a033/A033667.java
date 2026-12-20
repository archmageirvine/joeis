package irvine.oeis.a033;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A033667 Base 3 digital convolution sequence, (with smallest digits).
 * @author Sean A. Irvine
 */
public class A033667 extends CachedSequence {

  protected int base() {
    return 3;
  }

  /** Construct the sequence. */
  public A033667() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    final String s = Long.toString(n, base());
    Z sum = Z.ZERO;
    for (int m = 0; m < s.length(); ++m) {
      sum = sum.add(a(m).multiply(s.charAt(m) - '0'));
    }
    return sum;
  }
}
