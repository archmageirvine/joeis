package irvine.oeis.a196;

import irvine.oeis.ConsecutivePartitionRows;

/**
 * A196020 Irregular triangle read by rows: T(n,k), n &gt;= 1, k &gt;= 1, in which column k lists the odd numbers interleaved with k-1 zeros, and the first element of column k is in row k(k+1)/2.
 * interleaved with k-1 zeros, and the first element of column k is in row k(k+1)/2.
 * @author Gregory Morse
 */
public class A196020 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A196020() {
    super(Mode.ODD_START);
  }
}
