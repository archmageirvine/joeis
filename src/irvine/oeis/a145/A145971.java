package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145971 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a one by five or five by one block.
 * by five or five by one block.
 * @author Gregory Morse
 */
public class A145971 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145971() {
    super(1, "11111", Symmetry.HALF_TURN);
  }
}
