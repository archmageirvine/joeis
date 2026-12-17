package irvine.oeis.a325;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A325199 Number of integer partitions of n such that the difference between the length of the minimal triangular partition containing and the maximal triangular partition contained in the Young diagram is 2.
 * @author Gregory Morse
 */
public class A325199 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A325199() {
    super(0, false, p -> {
      int inner = p.length;
      int outer = 0;
      for (int k = 0; k < p.length; ++k) {
        inner = Math.min(inner, p[k] + k);
        outer = Math.max(outer, p[k] + k);
      }
      return outer - inner == 2;
    });
  }
}
