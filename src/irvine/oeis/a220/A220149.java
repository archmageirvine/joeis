package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A220149 Number of nX4 arrays of the minimum value of corresponding elements and their horizontal or diagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..2 nX4 array.
 * @author Gregory Morse
 */
public class A220149 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A220149() {
    super(4, 3, Directions.HORIZONTAL_ANTIDIAGONAL, true, false, true);
  }
}
