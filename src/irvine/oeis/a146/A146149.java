package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146149 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in an em 1,1 1,2 2,2 2,3 3,3 in any orientation.
 * connected only in an em 1,1 1,2 2,2 2,3 3,3 in any orientation.
 * @author Gregory Morse
 */
public class A146149 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146149() {
    super(1, "110-011-001", Symmetry.DIHEDRAL);
  }
}
