package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219849 Number of n X 5 arrays of the minimum value of corresponding elements and their horizontal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..2 n X 5 array.
 * @author Gregory Morse
 */
public class A219849 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219849() {
    super(5, 3, Directions.HORIZONTAL_ANTIDIAGONAL, true, false, false);
  }
}
