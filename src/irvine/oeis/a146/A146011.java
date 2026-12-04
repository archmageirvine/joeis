package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146011 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 3X3 tee 1,1 1,2 1,3 2,2 3,2 in any orientation.
 * connected only in a 3X3 tee 1,1 1,2 1,3 2,2 3,2 in any orientation.
 * @author Gregory Morse
 */
public class A146011 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146011() {
    super(1, "111-010-010", Symmetry.DIHEDRAL);
  }
}
