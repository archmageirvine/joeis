package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146828 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 1000-1111-0100-0100 pattern in any orientation.
 * connected only in a 1000-1111-0100-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146828 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146828() {
    super(1, "1000-1111-0100-0100", Symmetry.DIHEDRAL);
  }
}
