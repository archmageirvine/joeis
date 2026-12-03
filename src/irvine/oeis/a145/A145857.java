package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145857 Number of n X n binary arrays with all ones connected only in two by two blocks.
 * @author Gregory Morse
 */
public class A145857 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145857() {
    super(1, "11-11", Symmetry.NONE);
  }
}
