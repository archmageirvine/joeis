package irvine.oeis.a382;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A382303 Number of integer partitions of n with exactly as many ones as the next greatest multiplicity.
 * @author Gregory Morse
 */
public class A382303 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A382303() {
    super(0, false, p -> {
      int max = 0;
      int k = 0;
      while (k < p.length && p[k] > 1) {
        final int start = k++;
        while (k < p.length && p[k] == p[start]) {
          ++k;
        }
        max = Math.max(max, k - start);
      }
      return p.length - k == max;
    });
  }
}
