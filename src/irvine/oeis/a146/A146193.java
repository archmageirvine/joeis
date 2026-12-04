package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146193 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 101-111-100 pattern in any orientation.
 * connected only in a 101-111-100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146193 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146193() {
    super(1, "101-111-100", Symmetry.DIHEDRAL);
  }
}
