package irvine.oeis.a124;

import irvine.oeis.recur.MarkedSetPartitionRows;

/**
 * A124321 Triangle read by rows: T(n,k) is the number of set partitions of {1,2,...,n} (or of any n-set) having k blocks of odd size (0&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A124321 extends MarkedSetPartitionRows {

  /** Construct the sequence. */
  public A124321() {
    super(0, 0, n -> n, k -> k & 1, k -> true, false, false, null);
  }
}
