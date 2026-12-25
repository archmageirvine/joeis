package irvine.oeis.a299;

import irvine.oeis.triangle.ColexPartitionStatistic;

/**
 * A299774 Irregular triangle read by rows in which row n lists the indices of the partitions into equal parts in the list of colexicographically ordered partitions of n.
 * @author Gregory Morse
 */
public class A299774 extends ColexPartitionStatistic {

  /** Construct the sequence. */
  public A299774() {
    super(1, 1, 1, false, Statistic.EQUAL_INDEX);
  }
}
