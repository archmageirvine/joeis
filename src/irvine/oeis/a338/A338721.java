package irvine.oeis.a338;

import irvine.oeis.ConsecutivePartitionRows;

/**
 * A338721 Irregular triangle read by rows: T(n,k), n &gt;= 1, k &gt;= 1, in which column k lists the odd numbers k times, and the first element of column k is in row k(k+1)/2.
 * times, and the first element of column k is in row k(k+1)/2.
 * @author Gregory Morse
 */
public class A338721 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A338721() {
    super(Mode.ODD_REPEAT);
  }
}
