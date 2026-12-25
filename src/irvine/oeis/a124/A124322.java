package irvine.oeis.a124;

import irvine.oeis.recur.MarkedSetPartitionRows;

/**
 * A124322 Triangle read by rows: T(n,k) is the number of set partitions of {1,2,...,n} (or of any n-set) having k blocks of even size (0&lt;=k&lt;=floor(n/2)).
 * @author Gregory Morse
 */
public class A124322 extends MarkedSetPartitionRows {

  /** Construct the sequence. */
  public A124322() {
    super(0, 0, n -> n / 2, k -> 1 - (k & 1), k -> true, false, false, null);
  }
}
