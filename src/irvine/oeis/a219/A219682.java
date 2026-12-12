package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219682 Number of n X 4 arrays of the minimum value of corresponding elements and their horizontal, vertical or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..2 n X 4 array.
 * @author Gregory Morse
 */
public class A219682 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219682() {
    super(4, 3, Directions.VERTICAL_ANTIDIAGONAL, true, false, false);
  }
}
