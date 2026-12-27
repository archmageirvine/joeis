package irvine.oeis.a352;

import irvine.oeis.triangle.ProgressionPartitionStatistics;

/**
 * A352269 Irregular triangle read by rows: T(n,k) is the number of parts in the partition of n into 2*k-1 consecutive parts, 1 &lt;= k &lt;= A351846(n). T(n,k) = 0 if no such partition exists.
 * @author Gregory Morse
 */
public class A352269 extends ProgressionPartitionStatistics {

  /** Construct the sequence. */
  public A352269() {
    super(1, true, Statistic.LENGTH);
  }
}
