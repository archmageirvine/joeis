package irvine.oeis.a124;

import irvine.oeis.recur.MarkedSetPartitionRows;

/**
 * A124503 Triangle read by rows: T(n,k) is the number of set partitions of the set {1,2,...,n} (or of any n-set) containing k blocks of size 3 (0&lt;=k&lt;=floor(n/3)).
 * @author Gregory Morse
 */
public class A124503 extends MarkedSetPartitionRows {

  /** Construct the sequence. */
  public A124503() {
    super(0, 0, n -> n / 3, k -> k == 3 ? 1 : 0, k -> true, false, false, null);
  }
}
