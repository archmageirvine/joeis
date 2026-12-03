package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145935 Number of n X n binary arrays with all ones connected only in a 2X2 elbow 1,1 1,2 2,1 in any orientation.
 * @author Gregory Morse
 */
public class A145935 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145935() {
    super(1, "11-10", Symmetry.NONE);
  }
}
