package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146141 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 5-point barb 1,1 1,2 2,2 2,3 3,2 in any orientation.
 * connected only in a 5-point barb 1,1 1,2 2,2 2,3 3,2 in any orientation.
 * @author Gregory Morse
 */
public class A146141 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146141() {
    super(1, "110-011-010", Symmetry.DIHEDRAL);
  }
}
