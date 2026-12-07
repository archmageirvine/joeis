package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145790 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only either four adjacent vertically or four adjacent horizontally.
 * four adjacent vertically or four adjacent horizontally.
 * @author Gregory Morse
 */
public class A145790 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145790() {
    super(1, "1111", Symmetry.HORIZONTAL);
  }
}
