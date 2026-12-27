package irvine.oeis.a334;

import irvine.oeis.triangle.ProgressionPartitionStatistics;

/**
 * A334462 Irregular triangle read by rows: T(n,k) is the number of parts in the partition of n into k consecutive parts that differ by 4, n &gt;= 1, k &gt;= 1, and the first element of column k is in the row that is the k-th hexagonal number (A000384).
 * @author Gregory Morse
 */
public class A334462 extends ProgressionPartitionStatistics {

  /** Construct the sequence. */
  public A334462() {
    super(4, false, Statistic.LENGTH);
  }
}
