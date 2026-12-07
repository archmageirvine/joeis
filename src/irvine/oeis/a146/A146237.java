package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146237 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 110-111-001 pattern in any orientation.
 * connected only in a 110-111-001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146237 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146237() {
    super(1, "110-111-001", Symmetry.DIHEDRAL);
  }
}
