package irvine.oeis.a236;

import irvine.oeis.ConsecutivePartitionRows;

/**
 * A236104 Triangle read by rows: T(n,k), n &gt;= 1, k &gt;= 1, in which column k lists k copies of the positive squares in nondecreasing order, and the first element of column k is in row k(k+1)/2.
 * squares in nondecreasing order, and the first element of column k is in row k(k+1)/2.
 * @author Gregory Morse
 */
public class A236104 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A236104() {
    super(Mode.SQUARE);
  }
}
