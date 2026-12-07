package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146458 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 1100-0111-0010 pattern in any orientation.
 * connected only in a 1100-0111-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146458 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146458() {
    super(1, "1100-0111-0010", Symmetry.DIHEDRAL);
  }
}
