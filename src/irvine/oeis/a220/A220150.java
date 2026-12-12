package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A220150 Number of n X 5 arrays of the minimum value of corresponding elements and their horizontal or diagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..2 n X 5 array.
 * @author Gregory Morse
 */
public class A220150 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A220150() {
    super(5, 3, Directions.HORIZONTAL_ANTIDIAGONAL, true, false, true);
  }
}
