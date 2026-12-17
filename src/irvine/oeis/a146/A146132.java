package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146132 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in an N-pentomino with cells at 1,1 1,2 1,3 2,3 2,4 in any orientation.
 * @author Gregory Morse
 */
public class A146132 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146132() {
    super(1, "1110-0011", Symmetry.DIHEDRAL);
  }
}
