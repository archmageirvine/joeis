package irvine.oeis.a325;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A325182 Number of integer partitions of n such that the difference between the length of the minimal square containing and the maximal square contained in the Young diagram is 2.
 * @author Gregory Morse
 */
public class A325182 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A325182() {
    super(0, false, p -> {
      int d = 0;
      while (d < p.length && p[d] > d) {
        ++d;
      }
      return Math.max(p.length, p[0]) - d == 2;
    });
  }
}
