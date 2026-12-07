package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146583 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 0100-1100-0111 pattern in any orientation.
 * connected only in a 0100-1100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146583 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146583() {
    super(1, "0100-1100-0111", Symmetry.DIHEDRAL);
  }
}
