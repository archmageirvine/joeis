package irvine.oeis.a194;

import irvine.oeis.triangle.ColexPartitionStatistic;

/**
 * A194549 Triangle read by rows: T(n,k) = Dyson's rank of the k-th partition of n that does not contain 1 as a part, with partitions in lexicographic order.
 * @author Gregory Morse
 */
public class A194549 extends ColexPartitionStatistic {

  /** Construct the sequence. */
  public A194549() {
    super(1, 1, 1, true, Statistic.RANK);
  }
}
