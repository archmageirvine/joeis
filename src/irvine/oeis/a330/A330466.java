package irvine.oeis.a330;

import irvine.oeis.triangle.ProgressionPartitionStatistics;

/**
 * A330466 Irregular triangle read by rows: T(n,k) is the number of parts in the partition of n into k consecutive parts that differ by 2, n &gt;= 1, k &gt;= 1, and the first element of column k is in row k^2.
 * @author Gregory Morse
 */
public class A330466 extends ProgressionPartitionStatistics {

  /** Construct the sequence. */
  public A330466() {
    super(2, false, Statistic.LENGTH);
  }
}
