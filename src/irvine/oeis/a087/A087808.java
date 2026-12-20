package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A087808 a(0) = 0; a(2n) = 2a(n), a(2n+1) = a(n) + 1.
 * @author Georg Fischer
 */
public class A087808 extends CachedSequence {

  /** Construct the sequence. */
  public A087808() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    final int half = n / 2;
    return n == 0 ? Z.ZERO : (((n & 1) == 0)
      ? a(half).multiply2()
      : a(half).add(1));
  }
}
