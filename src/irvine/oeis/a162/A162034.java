package irvine.oeis.a162;

import irvine.oeis.array.OrderedSymmetricBinary;

/**
 * A162034 Number of n X n symmetric binary arrays with rows, considered as binary numbers, in nondecreasing order, and all main diagonal and antidiagonal elements zero.
 * @author Gregory Morse
 */
public class A162034 extends OrderedSymmetricBinary {

  /** Construct the sequence. */
  public A162034() {
    super(false, false, Rule.DIAGONALS, 0);
  }
}
