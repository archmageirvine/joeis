package irvine.oeis.a329;

import irvine.oeis.triangle.ProgressionPartitionStatistics;

/**
 * A329255 Irregular triangle read by rows: T(n,k) is greatest positive integer &lt;= n that have a partition into k consecutive parts, 1 &lt;= k &lt;= A003056(n), n &gt;= 1.
 * @author Gregory Morse
 */
public class A329255 extends ProgressionPartitionStatistics {

  /** Construct the sequence. */
  public A329255() {
    super(1, false, Statistic.LAST_TOTAL);
  }
}
