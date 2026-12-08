package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146040 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all 1's connected only in a 2 X 4 tee 1,1 1,2 1,3 2,3 1,4 in any orientation.
 * only in a 2 X 4 tee 1,1 1,2 1,3 2,3 1,4 in any orientation.
 * @author Gregory Morse
 */
public class A146040 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146040() {
    super(1, "1111-0010", Symmetry.AXES);
  }
}
