package irvine.oeis.a261;

import irvine.oeis.ConsecutivePartitionRows;

/**
 * A261699 Triangle read by rows: T(n,k), n &gt;= 1, k &gt;= 1, in which column k lists positive terms interleaved with k-1 zeros, starting in row k(k+1)/2. If k is odd the positive terms of column k are k's, otherwise if k is even the positive terms of column k are the odd numbers greater than k in increasing order.
 * with k-1 zeros, starting in row k(k+1)/2. If k is odd the positive terms of column k are k's, otherwise if k is
 * even the positive terms of column k are the odd numbers greater than k in increasing order.
 * @author Gregory Morse
 */
public class A261699 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A261699() {
    super(Mode.ODD_PARTS);
  }
}
