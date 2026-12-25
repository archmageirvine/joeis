package irvine.oeis.a271;

import irvine.oeis.recur.MarkedSetPartitionRows;

/**
 * A271024 Number T(n,k) of set partitions of [n] having exactly k pairs (i,j) with i &lt; j such that i and j are in different blocks; triangle T(n,k), n &gt;= 0, 0 &lt;= k &lt;= n*(n-1)/2 read by rows.
 * @author Gregory Morse
 */
public class A271024 extends MarkedSetPartitionRows {

  /** Construct the sequence. */
  public A271024() {
    super(0, 0, n -> n * (n - 1) / 2, k -> k * (k - 1) / 2, k -> true, false, true, null);
  }
}
