package irvine.oeis.a365;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A365072 Number of integer partitions of n such that no distinct part can be written as a (strictly) positive linear combination of the other distinct parts.
 * @author Gregory Morse
 */
public class A365072 extends PartitionPredicateSequence {

  private static boolean independent(final int[] parts) {
    // Only the largest part can be a positive combination of all the others.
    int excess = parts[0];
    for (int k = 1; k < parts.length; ++k) {
      if (parts[k] != parts[k - 1]) {
        excess -= parts[k];
        if (excess < 0) {
          return true;
        }
      }
    }
    final boolean[] attainable = new boolean[excess + 1];
    attainable[0] = true;
    for (int k = 1; k < parts.length; ++k) {
      final int part = parts[k];
      if (part != parts[k - 1]) {
        for (int j = part; j <= excess; ++j) {
          attainable[j] |= attainable[j - part];
        }
      }
    }
    return !attainable[excess];
  }

  /** Construct the sequence. */
  public A365072() {
    super(0, true, A365072::independent);
  }
}
