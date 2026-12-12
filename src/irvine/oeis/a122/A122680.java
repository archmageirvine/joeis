package irvine.oeis.a122;

import irvine.oeis.FixedStepDiagonalWalk;

/**
 * A122680 Number of possible basketball games that end in a tie (n:n). Equivalently, the number of walks on the square lattice from (0,0) to (n,n) where the allowed steps are {(1,0),(2,0),(3,0), (0,1),(0,2),(0,3)}.
 * @author Gregory Morse
 */
public class A122680 extends FixedStepDiagonalWalk {

  /** Construct the sequence. */
  public A122680() {
    super(false, false, new int[] {1, 0}, new int[] {0, 1}, new int[] {2, 0}, new int[] {0, 2}, new int[] {3, 0}, new int[] {0, 3});
  }
}
