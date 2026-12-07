package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146663 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 1100-0111-0001 pattern in any orientation.
 * connected only in a 1100-0111-0001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146663 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146663() {
    super(1, "1100-0111-0001", Symmetry.DIHEDRAL);
  }
}
