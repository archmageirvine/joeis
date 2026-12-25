package irvine.oeis.a244;

import irvine.oeis.triangle.ColexPartitionStatistic;

/**
 * A244966 Triangle read by rows: T(n,k) is the difference between the largest and the smallest part of the k-th partition in the list of colexicographically ordered partitions of n, with n&gt;=1 and 1&lt;=k&lt;=p(n), where p(n) is the number of partitions of n.
 * @author Gregory Morse
 */
public class A244966 extends ColexPartitionStatistic {

  /** Construct the sequence. */
  public A244966() {
    super(1, 1, 1, false, Statistic.RANGE);
  }
}
