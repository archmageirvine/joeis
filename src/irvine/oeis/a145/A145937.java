package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145937 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 2X2 elbow 1,1 1,2 2,1 in any orientation.
 * only in a 2X2 elbow 1,1 1,2 2,1 in any orientation.
 * @author Gregory Morse
 */
public class A145937 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145937() {
    super(1, "11-10", Symmetry.AXES);
  }
}
