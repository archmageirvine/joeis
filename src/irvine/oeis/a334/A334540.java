package irvine.oeis.a334;

import irvine.oeis.triangle.ProgressionPartitionStatistics;

/**
 * A334540 Irregular triangle read by rows: T(n,k) is the number of parts in the partition of n into k consecutive parts that differ by 5, n &gt;= 1, k &gt;= 1, and the first element of column k is in the row that is the k-th heptagonal number (A000566).
 * @author Gregory Morse
 */
public class A334540 extends ProgressionPartitionStatistics {

  /** Construct the sequence. */
  public A334540() {
    super(5, false, Statistic.LENGTH);
  }
}
