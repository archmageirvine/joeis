package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219885 Number of 4Xn arrays of the minimum value of corresponding elements and their horizontal, diagonal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..2 4Xn array.
 * @author Gregory Morse
 */
public class A219885 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219885() {
    super(4, 3, Directions.VERTICAL_BOTH_DIAGONALS, false, true, false);
  }
}
