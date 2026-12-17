package irvine.oeis.a281;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A281270 a(n) is the number of closed BCK (a.k.a. affine) lambda terms of size n.
 * @author Gregory Morse
 */
public class A281270 extends CachedSequence {

  /** Construct the sequence. */
  public A281270() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n < 2) {
      return Z.ZERO;
    }
    Z sum = a(n - 1).add(1);
    for (int k = 2; k <= n - 3; ++k) {
      sum = sum.add(a(k).multiply(a(n - 1 - k).add(2L * k)));
    }
    return sum;
  }
}
