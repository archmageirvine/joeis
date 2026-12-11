package irvine.oeis.a218;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A218901 Number of 5Xn arrays of the minimum value of corresponding elements and their horizontal, diagonal or antidiagonal neighbors in a random 0..1 5Xn array.
 * @author Gregory Morse
 */
public class A218901 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A218901() {
    super(5, 2, Directions.VERTICAL_BOTH_DIAGONALS);
  }
}
