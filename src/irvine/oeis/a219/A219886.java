package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219886 Number of 5 X n arrays of the minimum value of corresponding elements and their horizontal, diagonal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..2 5 X n array.
 * @author Gregory Morse
 */
public class A219886 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219886() {
    super(5, 3, Directions.VERTICAL_BOTH_DIAGONALS, false, true, false);
  }
}
