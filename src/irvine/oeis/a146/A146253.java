package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146253 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 110-111-011 pattern in any orientation.
 * connected only in a 110-111-011 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146253 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146253() {
    super(1, "110-111-011", Symmetry.DIHEDRAL);
  }
}
