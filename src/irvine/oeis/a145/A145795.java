package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145795 Number of n X n binary arrays symmetric under 90-degree rotation with all ones connected only either four adjacent vertically or four adjacent horizontally.
 * adjacent vertically or four adjacent horizontally.
 * @author Gregory Morse
 */
public class A145795 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145795() {
    super(1, "1111", Symmetry.QUARTER_TURN);
  }
}
