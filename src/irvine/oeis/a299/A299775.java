package irvine.oeis.a299;

import irvine.oeis.triangle.ColexPartitionStatistic;

/**
 * A299775 Irregular triangle read by rows in which row n lists the indices of the partitions into consecutive parts in the list of colexicographically ordered partitions of n.
 * @author Gregory Morse
 */
public class A299775 extends ColexPartitionStatistic {

  /** Construct the sequence. */
  public A299775() {
    super(1, 1, 1, false, Statistic.CONSECUTIVE_INDEX);
  }
}
