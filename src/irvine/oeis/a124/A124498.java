package irvine.oeis.a124;

import irvine.oeis.recur.MarkedSetPartitionRows;

/**
 * A124498 Triangle read by rows: T(n,k) is the number of set partitions of the set {1,2,...,n} containing k blocks of size 2 (0 &lt;= k &lt;= floor(n/2)).
 * @author Gregory Morse
 */
public class A124498 extends MarkedSetPartitionRows {

  /** Construct the sequence. */
  public A124498() {
    super(0, 0, n -> n / 2, k -> k == 2 ? 1 : 0, k -> true, false, false, null);
  }
}
