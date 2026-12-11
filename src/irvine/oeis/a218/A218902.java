package irvine.oeis.a218;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A218902 Number of 6Xn arrays of the minimum value of corresponding elements and their horizontal, diagonal or antidiagonal neighbors in a random 0..1 6Xn array.
 * @author Gregory Morse
 */
public class A218902 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A218902() {
    super(6, 2, Directions.VERTICAL_BOTH_DIAGONALS);
  }
}
