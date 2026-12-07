package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145941 Number of n X n binary arrays symmetric under 90-degree rotation with all ones connected only in a 2 X 2 elbow 1,1 1,2 2,1 in any orientation.
 * elbow 1,1 1,2 2,1 in any orientation.
 * @author Gregory Morse
 */
public class A145941 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145941() {
    super(1, "11-10", Symmetry.QUARTER_TURN);
  }
}
