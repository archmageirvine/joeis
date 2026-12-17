package irvine.oeis.a380;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a003.A003030;

/**
 * A380374 Number of ways to topologically sort the strong components of a labeled digraph on [n].
 * @author Gregory Morse
 */
public class A380374 extends CachedSequence {

  private final DirectSequence mStrong = DirectSequence.create(new A003030());

  /** Construct the sequence. */
  public A380374() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      final Z ways = Binomial.binomial(n, k).shiftLeft((long) k * (n - k));
      sum = sum.add(ways.multiply(mStrong.a(k)).multiply(a(n - k)));
    }
    return sum;
  }
}
