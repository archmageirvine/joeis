package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146466 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 1100-0111-0100 pattern in any orientation.
 * connected only in a 1100-0111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146466 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146466() {
    super(1, "1100-0111-0100", Symmetry.DIHEDRAL);
  }
}
