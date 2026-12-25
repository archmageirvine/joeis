package irvine.oeis.a207;

import irvine.oeis.triangle.ColexPartitionStatistic;

/**
 * A207034 Sum of all parts minus the number of parts of the n-th partition in the list of colexicographically ordered partitions of j, if 1&lt;=n&lt;=A000041(j).
 * @author Gregory Morse
 */
public class A207034 extends ColexPartitionStatistic {

  /** Construct the sequence. */
  public A207034() {
    super(1, 1, 1, true, Statistic.EXCESS);
  }
}
