package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145864 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in two by two blocks.
 * two blocks.
 * @author Gregory Morse
 */
public class A145864 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145864() {
    super(1, "11-11", Symmetry.HALF_TURN);
  }
}
