package irvine.oeis.a211;

import irvine.oeis.ConsecutivePartitionRows;

/**
 * A211343 Triangle read by rows: T(n,k), n &gt;= 1, k &gt;= 1, in which column k lists the positive integers interleaved with k-1 zeros, and the first element of column k is in row k(k+1)/2.
 * interleaved with k-1 zeros, and the first element of column k is in row k(k+1)/2.
 * @author Gregory Morse
 */
public class A211343 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A211343() {
    super(Mode.START);
  }
}
