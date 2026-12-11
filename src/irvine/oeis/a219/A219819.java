package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219819 Number of 5 X n arrays of the minimum value of corresponding elements and their horizontal, vertical or diagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..2 5 X n array.
 * @author Gregory Morse
 */
public class A219819 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219819() {
    super(5, 3, Directions.VERTICAL_DIAGONAL, false, true, false);
  }
}
