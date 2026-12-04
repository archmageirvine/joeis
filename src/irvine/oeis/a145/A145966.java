package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145966 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a one by five or five by one block.
 * only in a one by five or five by one block.
 * @author Gregory Morse
 */
public class A145966 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145966() {
    super(1, "11111", Symmetry.AXES);
  }
}
