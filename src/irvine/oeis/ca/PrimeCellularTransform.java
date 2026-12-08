package irvine.oeis.ca;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterNumberSequence;

/**
 * One elementary cellular automaton step on the prime characteristic word.
 * @author Gregory Morse
 */
public class PrimeCellularTransform extends FilterNumberSequence {

  /**
   * Construct the sequence.
   * @param rule the elementary rule
   */
  protected PrimeCellularTransform(final int rule) {
    super(1, 1, n -> ((rule >>> pattern(n)) & 1) != 0);
  }

  private static int pattern(final long n) {
    return (Predicates.PRIME.is(n - 2) ? 4 : 0)
      | (Predicates.PRIME.is(n - 1) ? 2 : 0)
      | (Predicates.PRIME.is(n) ? 1 : 0);
  }
}
