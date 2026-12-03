package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145952 Number of n X n binary arrays with all ones connected only in a zee 1,1 1,2 2,2 2,3 in any orientation.
 * @author Gregory Morse
 */
public class A145952 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145952() {
    super(1, "110-011", Symmetry.NONE);
  }
}
