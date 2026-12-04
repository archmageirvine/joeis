package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146261 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 110-111-101 pattern in any orientation.
 * connected only in a 110-111-101 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146261 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146261() {
    super(1, "110-111-101", Symmetry.DIHEDRAL);
  }
}
