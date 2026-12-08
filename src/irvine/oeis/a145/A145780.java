package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145780 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only either two adjacent vertically or two adjacent horizontally.
 * adjacent vertically or two adjacent horizontally.
 * @author Gregory Morse
 */
public class A145780 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145780() {
    super(1, "11", Symmetry.HALF_TURN, true);
  }
}
