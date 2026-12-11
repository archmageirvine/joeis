package irvine.oeis.a218;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A218052 Number of n X 4 arrays of the minimum value of corresponding elements and their horizontal, vertical, diagonal or antidiagonal neighbors in a random 0..3 n X 4 array.
 * @author Gregory Morse
 */
public class A218052 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A218052() {
    super(4, 4, Directions.KING);
  }
}
