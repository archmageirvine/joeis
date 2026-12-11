package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A220157 Number of 5Xn arrays of the minimum value of corresponding elements and their horizontal or diagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..2 5Xn array.
 * @author Gregory Morse
 */
public class A220157 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A220157() {
    super(5, 3, Directions.VERTICAL_ONLY_ANTIDIAGONAL, false, true, true);
  }
}
