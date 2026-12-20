package irvine.oeis.a067;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a000.A000041;

/**
 * A067687 Expansion of 1/( 1 - x / Product_{n&gt;=1} (1-x^n) ).
 * @author Georg Fischer
 */
public class A067687 extends CachedSequence {

  private final A000041 mSeq = new A000041();

  /** Construct the sequence. */
  public A067687() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    // a(n) = Sum_{k=1..n} A000041(k-1)*a(n-k) for n > 0.
    final int n = index.intValueExact();
    return n == 0 ? Z.ONE : Integers.SINGLETON.sum(1, n, k -> mSeq.a(k - 1).multiply(a(n - k)));
  }
}
