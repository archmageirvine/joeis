package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145939 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 2 X 2 elbow 1,1 1,2 2,1 in any orientation.
 * in a 2 X 2 elbow 1,1 1,2 2,1 in any orientation.
 * @author Gregory Morse
 */
public class A145939 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145939() {
    super(1, "11-10", Symmetry.DIAGONALS);
  }
}
