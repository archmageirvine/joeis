package irvine.oeis.a287;

import irvine.oeis.RecentBlockPartitions;
import irvine.oeis.triangle.LambdaTable;

/**
 * A287640 Number T(n,k) of set partitions of [n], where k is minimal such that for all j in [n]: j is member of block b implies b = 1 or at least one of j-1, ..., j-k is member of a block &gt;= b-1; triangle T(n,k), n &gt;= 0, 0 &lt;= k &lt;= max(floor(n/2), n-2), read by rows.
 * @author Gregory Morse
 */
public class A287640 extends LambdaTable {

  /** Construct the sequence. */
  public A287640() {
    super(0, 0, r -> new Integer[] {0, Math.max(r / 2, r - 2)}, RecentBlockPartitions::minimal);
  }
}
