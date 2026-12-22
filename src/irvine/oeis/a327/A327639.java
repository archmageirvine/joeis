package irvine.oeis.a327;

import irvine.oeis.gf.NestedPartitions;
import irvine.oeis.triangle.LambdaTable;

/**
 * A327639 Number T(n,k) of proper k-times partitions of n; triangle T(n,k), n &gt;= 0, 0 &lt;= k &lt;= max(0,n-1), read by rows.
 * @author Gregory Morse
 */
public class A327639 extends LambdaTable {

  private static final NestedPartitions PARTITIONS = new NestedPartitions(false, NestedPartitions.Statistic.COUNT);

  /** Construct the sequence. */
  public A327639() {
    super(0, 0, n -> new Integer[] {0, n < 0 ? -1 : Math.max(0, n - 1)}, PARTITIONS::proper);
  }
}
