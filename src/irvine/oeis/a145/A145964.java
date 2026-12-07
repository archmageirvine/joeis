package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145964 Number of n X n binary arrays with all ones connected only in a one by five or five by one block.
 * @author Gregory Morse
 */
public class A145964 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145964() {
    super(1, "11111", Symmetry.NONE);
  }
}
