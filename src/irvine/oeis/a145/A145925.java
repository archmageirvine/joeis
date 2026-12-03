package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145925 Number of n X n binary arrays with all ones connected only in a tee 1,1 1,2 1,3 2,2 in any orientation.
 * @author Gregory Morse
 */
public class A145925 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145925() {
    super(1, "111-010", Symmetry.NONE);
  }
}
