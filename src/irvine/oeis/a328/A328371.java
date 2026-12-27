package irvine.oeis.a328;

import irvine.oeis.triangle.ProgressionPartitionStatistics;

/**
 * A328371 Irregular triangle read by rows: T(n,k) is the sum of all parts of all partitions of all positive integers &lt;= n into k consecutive parts.
 * @author Gregory Morse
 */
public class A328371 extends ProgressionPartitionStatistics {

  /** Construct the sequence. */
  public A328371() {
    super(1, false, Statistic.CUMULATIVE_TOTAL);
  }
}
