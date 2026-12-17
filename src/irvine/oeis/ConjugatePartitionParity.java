package irvine.oeis;

import java.util.function.Predicate;

/**
 * Parities of parts and conjugate parts. The number of odd columns is
 * the alternating sum of the row lengths.
 * @author Gregory Morse
 */
public class ConjugatePartitionParity extends PartitionStatisticsSequence {

  /**
   * Construct the sequence.
   * @param predicate test on nonempty partitions
   */
  protected ConjugatePartitionParity(final Predicate<int[]> predicate) {
    super(0, true, predicate);
  }

  /** Number of odd parts. */
  protected static long odd(final int[] p) {
    return HeinzPartitionSequence.odd(p);
  }

  /** Number of even columns. */
  protected static long evenColumns(final int[] p) {
    return p[0] - alternating(p);
  }
}
