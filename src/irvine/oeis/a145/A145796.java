package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145796 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only either four adjacent vertically or four adjacent horizontally.
 * four adjacent vertically or four adjacent horizontally.
 * @author Gregory Morse
 */
public class A145796 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145796() {
    super(1, "1111", Symmetry.HALF_TURN, true);
  }
}
