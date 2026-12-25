package irvine.oeis.a141;

import irvine.oeis.triangle.ColexPartitionStatistic;

/**
 * A141285 Largest part of the n-th partition of j in the list of colexicographically ordered partitions of j, if 1 &lt;= n &lt;= A000041(j).
 * @author Gregory Morse
 */
public class A141285 extends ColexPartitionStatistic {

  /** Construct the sequence. */
  public A141285() {
    super(1, 1, 1, true, Statistic.MAXIMUM);
  }
}
