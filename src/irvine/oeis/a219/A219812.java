package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219812 Number of nX4 arrays of the minimum value of corresponding elements and their horizontal, vertical or diagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..2 nX4 array.
 * @author Gregory Morse
 */
public class A219812 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219812() {
    super(4, 3, Directions.VERTICAL_DIAGONAL, true, false, false);
  }
}
