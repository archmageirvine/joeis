package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146285 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 111-110-111 pattern in any orientation.
 * connected only in a 111-110-111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146285 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146285() {
    super(1, "111-110-111", Symmetry.DIHEDRAL);
  }
}
