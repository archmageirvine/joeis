package irvine.oeis.a235;

import irvine.oeis.ConsecutivePartitionRows;

/**
 * A235791 Irregular triangle read by rows: T(n,k), n &gt;= 1, k &gt;= 1, in which column k lists k copies of every positive integer in nondecreasing order, and the first element of column k is in row k(k+1)/2.
 * positive integer in nondecreasing order, and the first element of column k is in row k(k+1)/2.
 * @author Gregory Morse
 */
public class A235791 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A235791() {
    super(Mode.COUNT);
  }
}
