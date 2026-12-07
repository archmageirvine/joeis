package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145779 Number of n X n binary arrays symmetric under 90-degree rotation with all ones connected only either two adjacent vertically or two adjacent horizontally.
 * adjacent vertically or two adjacent horizontally.
 * @author Gregory Morse
 */
public class A145779 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145779() {
    super(1, "11", Symmetry.QUARTER_TURN);
  }
}
