package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145927 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a tee 1,1 1,2 1,3 2,2 in any orientation.
 * only in a tee 1,1 1,2 1,3 2,2 in any orientation.
 * @author Gregory Morse
 */
public class A145927 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145927() {
    super(1, "111-010", Symmetry.AXES);
  }
}
