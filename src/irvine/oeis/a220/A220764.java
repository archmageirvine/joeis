package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A220764 Number of 4Xn arrays of the minimum value of corresponding elements and their horizontal, diagonal or antidiagonal neighbors in a random 0..3 4Xn array.
 * @author Gregory Morse
 */
public class A220764 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A220764() {
    super(4, 4, Directions.VERTICAL_BOTH_DIAGONALS);
  }
}
