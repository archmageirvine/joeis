package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146269 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 110-111-110 pattern in any orientation.
 * connected only in a 110-111-110 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146269 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146269() {
    super(1, "110-111-110", Symmetry.DIHEDRAL);
  }
}
