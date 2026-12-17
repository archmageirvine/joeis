package irvine.oeis.a245;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A245228 Number of nonisomorphic subsets of n cards of a standard deck of 52 cards under action of symmetric group S_4 acting on the suits.
 * @author Georg Fischer, Gregory Morse
 */
public class A245228 extends FiniteSequence {

  private static void accumulate(final long[] counts, final int multiplicity, final int... cycles) {
    final long[] fixed = new long[counts.length];
    fixed[0] = multiplicity;
    for (int rank = 0; rank < 13; ++rank) {
      for (final int cycle : cycles) {
        for (int k = fixed.length - 1; k >= cycle; --k) {
          fixed[k] += fixed[k - cycle];
        }
      }
    }
    for (int k = 0; k < counts.length; ++k) {
      counts[k] += fixed[k];
    }
  }

  /** Construct the sequence. */
  public A245228() {
    super(0, FINITE, new Z[0]);
    // Burnside over the five cycle types of permutations of the suits.
    final long[] counts = new long[53];
    accumulate(counts, 1, 1, 1, 1, 1);
    accumulate(counts, 6, 2, 1, 1);
    accumulate(counts, 3, 2, 2);
    accumulate(counts, 8, 3, 1);
    accumulate(counts, 6, 4);
    for (final long c : counts) {
      add(Z.valueOf(c / 24));
    }
  }
}
