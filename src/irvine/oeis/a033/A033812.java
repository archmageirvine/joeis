package irvine.oeis.a033;

import irvine.oeis.FiniteSequence;

/**
 * A033812 The Loh-Shu 3 X 3 magic square, lexicographically largest variant when read by columns.
 * @author Georg Fischer, Gregory Morse
 */
public class A033812 extends FiniteSequence {

  // Opposite cells sum to twice the center; every line sums to three times it.
  protected A033812(final long center, final long leftDelta, final long rightDelta) {
    this(square(center, leftDelta, rightDelta));
  }

  protected A033812(final long[] terms) {
    super(1, FINITE, terms);
  }

  protected static long[] square(final long center, final long leftDelta, final long rightDelta) {
    return new long[] {
      center + leftDelta, center - leftDelta - rightDelta, center + rightDelta,
      center - leftDelta + rightDelta, center, center + leftDelta - rightDelta,
      center - rightDelta, center + leftDelta + rightDelta, center - leftDelta
    };
  }

  /** Construct the sequence. */
  public A033812() {
    this(5, 3, 1);
  }
}
