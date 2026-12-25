package irvine.oeis.a187;

import irvine.oeis.recur.MarkedSetPartitionRows;

/**
 * A187784 Triangular array read by rows: T(n,k) is the number of ordered set partitions of {1,2,...,n} with exactly k singletons, n&gt;=0, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A187784 extends MarkedSetPartitionRows {

  /** Construct the sequence. */
  public A187784() {
    super(0, 0, n -> n, k -> k == 1 ? 1 : 0, k -> true, true, false, null);
  }
}
