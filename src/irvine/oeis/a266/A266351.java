package irvine.oeis.a266;

import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A266351 Start with a(1) = 1, then always choose for a(n) the least unused number such that A057889(a(n)*a(n-1)) = A057889(a(n)) * A057889(a(n-1)), where A057889 is a bijective base-2 reverse.
 * @author Gregory Morse
 */
public class A266351 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A266351() {
    super(2);
  }

  protected long image(final long n) {
    // Reverse the odd part, leaving the trailing zeros in place.
    return (Long.reverse(n) >>> Long.numberOfLeadingZeros(n)) << Long.numberOfTrailingZeros(n);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return image((long) last * k) == image(last) * image(k);
  }
}
