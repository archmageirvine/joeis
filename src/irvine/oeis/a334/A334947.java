package irvine.oeis.a334;

import irvine.oeis.triangle.ProgressionPartitionStatistics;

/**
 * A334947 Irregular triangle read by rows: T(n,k) is the number of parts in the partition of n into k consecutive parts that differ by 6, n &gt;= 1, k &gt;= 1, and the first element of column k is in the row that is the k-th octagonal number (A000567).
 * @author Gregory Morse
 */
public class A334947 extends ProgressionPartitionStatistics {

  /** Construct the sequence. */
  public A334947() {
    super(6, false, Statistic.LENGTH);
  }
}
