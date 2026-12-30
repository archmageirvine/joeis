package irvine.oeis.a401;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A401282 Number of binary matrices with n rows, all column sums 2 and row sums at most 2.
 * @author Gregory Morse
 */
public class A401282 extends RowSumSequence {

  /** Construct the sequence. */
  public A401282() {
    super(0, new A401281());
  }
}
