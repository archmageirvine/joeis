package irvine.oeis.a243;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;

/**
 * A243951 Self-convolution square-root of A243950, which is the sums of the squares of the q-binomial coefficients for q=2 in rows of triangle A022166.
 * @author Gregory Morse
 */
public class A243951 extends CachedSequence {

  private final DirectSequence mSquares = DirectSequence.create(new A243950());

  /** Construct the sequence. */
  public A243951() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    Z total = mSquares.a(n);
    for (int k = 1; k < n; ++k) {
      total = total.subtract(a(k).multiply(a(n - k)));
    }
    return n == 0 ? total : total.divide2();
  }
}
