package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145965 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a one by five or five by one block.
 * by five or five by one block.
 * @author Gregory Morse
 */
public class A145965 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145965() {
    super(1, "11111", Symmetry.HORIZONTAL);
  }
}
