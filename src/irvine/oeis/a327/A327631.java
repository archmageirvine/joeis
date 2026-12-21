package irvine.oeis.a327;

import irvine.oeis.gf.NestedPartitions;
import irvine.oeis.triangle.LambdaTable;

/**
 * A327631 Number T(n,k) of parts in all proper k-times partitions of n; triangle T(n,k), n &gt;= 1, 0 &lt;= k &lt;= n-1, read by rows.
 * @author Gregory Morse
 */
public class A327631 extends LambdaTable {

  private static final NestedPartitions PARTITIONS = new NestedPartitions(false, NestedPartitions.Statistic.LEAVES);

  /** Construct the sequence. */
  public A327631() {
    super(1, 1, n -> new Integer[] {0, n - 1}, PARTITIONS::proper);
  }
}
