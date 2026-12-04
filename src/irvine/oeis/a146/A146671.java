package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146671 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 1100-0111-0110 pattern in any orientation.
 * connected only in a 1100-0111-0110 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146671 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146671() {
    super(1, "1100-0111-0110", Symmetry.DIHEDRAL);
  }
}
