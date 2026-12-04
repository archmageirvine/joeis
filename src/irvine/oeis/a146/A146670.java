package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146670 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1100-0111-0110 pattern in any orientation.
 * in a 1100-0111-0110 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146670 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146670() {
    super(1, "1100-0111-0110", Symmetry.DIAGONALS);
  }
}
