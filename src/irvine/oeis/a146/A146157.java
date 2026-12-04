package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146157 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only either as two by three or three by two blocks.
 * connected only either as two by three or three by two blocks.
 * @author Gregory Morse
 */
public class A146157 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146157() {
    super(1, "111-111", Symmetry.DIHEDRAL);
  }
}
