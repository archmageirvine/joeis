package irvine.oeis.a328;

import irvine.oeis.triangle.ProgressionPartitionStatistics;

/**
 * A328368 Irregular triangle read by rows: T(n,k) is the total number of parts in all partitions of all positive integers &lt;= n into k consecutive parts.
 * @author Gregory Morse
 */
public class A328368 extends ProgressionPartitionStatistics {

  /** Construct the sequence. */
  public A328368() {
    super(1, false, Statistic.CUMULATIVE_LENGTH);
  }
}
