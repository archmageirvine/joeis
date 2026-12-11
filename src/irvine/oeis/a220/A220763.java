package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A220763 Number of 3Xn arrays of the minimum value of corresponding elements and their horizontal, diagonal or antidiagonal neighbors in a random 0..3 3Xn array.
 * @author Gregory Morse
 */
public class A220763 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A220763() {
    super(3, 4, Directions.VERTICAL_BOTH_DIAGONALS);
  }
}
