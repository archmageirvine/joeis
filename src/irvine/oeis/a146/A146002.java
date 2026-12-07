package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146002 Number of n X n binary arrays symmetric about the diagonal and under 90-degree rotation with all ones connected only in a 3 X 3 "plus" shape (e.g., consisting of the points at the coordinates (2,1), (2,2), (2,3), (1,2), (3,2)).
 * connected only in a 3 X 3 "plus" shape (e.g., consisting of the points at the coordinates (2,1), (2,2), (2,3),
 * (1,2), (3,2)).
 * @author Gregory Morse
 */
public class A146002 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146002() {
    super(1, "010-111-010", Symmetry.DIHEDRAL);
  }
}
