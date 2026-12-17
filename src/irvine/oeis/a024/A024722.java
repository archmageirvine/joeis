package irvine.oeis.a024;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A024722 a(n) = Sum_{i=1..floor((n+1)/4)} a(2*i-1) * a(n-2*i+1), with a(1)=a(2)=1.
 * @author Sean A. Irvine
 */
public class A024722 extends CachedSequence {

  /** Construct the sequence. */
  public A024722() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() - 1;
    if (n < 2) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 0; k < (n + 2) / 4; ++k) {
      sum = sum.add(a(2 * k + 1).multiply(a(n - 2 * k)));
    }
    return sum;
  }
}
