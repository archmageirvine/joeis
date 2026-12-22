package irvine.oeis.a327;

import irvine.oeis.gf.NestedPartitions;
import irvine.oeis.triangle.LambdaTable;

/**
 * A327632 Number T(n,k) of parts in all proper k-times partitions of n into distinct parts; triangle T(n,k), n &gt;= 1, 0 &lt;= k &lt;= max(0,n-2), read by rows.
 * @author Gregory Morse
 */
public class A327632 extends LambdaTable {

  private static final NestedPartitions PARTITIONS = new NestedPartitions(true, NestedPartitions.Statistic.LEAVES);

  /** Construct the sequence. */
  public A327632() {
    super(1, 1, n -> new Integer[] {0, n < 1 ? -1 : Math.max(0, n - 2)}, PARTITIONS::proper);
  }
}
