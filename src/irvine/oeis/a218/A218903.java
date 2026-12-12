package irvine.oeis.a218;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A218903 Number of 7Xn arrays of the minimum value of corresponding elements and their horizontal, diagonal or antidiagonal neighbors in a random 0..1 7Xn array.
 * @author Gregory Morse
 */
public class A218903 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A218903() {
    super(7, 2, Directions.VERTICAL_BOTH_DIAGONALS);
  }
}
