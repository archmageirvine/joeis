package irvine.oeis.a194;

import irvine.oeis.triangle.ColexPartitionStatistic;

/**
 * A194548 Triangle read by rows: T(n,k) = number of parts in the k-th partition of n that does not contain 1 as a part, with partitions in lexicographic order.
 * @author Gregory Morse
 */
public class A194548 extends ColexPartitionStatistic {

  /** Construct the sequence. */
  public A194548() {
    super(1, 1, 1, true, Statistic.LENGTH);
  }
}
