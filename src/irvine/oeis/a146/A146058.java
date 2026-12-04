package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146058 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 2X3 U in any orientation.
 * in a 2X3 U in any orientation.
 * @author Gregory Morse
 */
public class A146058 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146058() {
    super(1, "101-111", Symmetry.DIAGONALS);
  }
}
