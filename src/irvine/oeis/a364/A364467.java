package irvine.oeis.a364;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A364467 Number of integer partitions of n where some part is the difference of two consecutive parts.
 * @author Gregory Morse
 */
public class A364467 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A364467() {
    super(0, false, p -> {
      for (int k = 1; k < p.length; ++k) {
        final int diff = p[k - 1] - p[k];
        for (int j = p.length - 1; j >= 0 && p[j] <= diff; --j) {
          if (p[j] == diff) {
            return true;
          }
        }
      }
      return false;
    });
  }
}
