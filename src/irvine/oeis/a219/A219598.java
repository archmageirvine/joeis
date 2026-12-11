package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219598 Number of 5Xn arrays of the minimum value of corresponding elements and their horizontal or vertical neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..2 5Xn array.
 * @author Gregory Morse
 */
public class A219598 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219598() {
    super(5, 3, Directions.VERTICAL, false, true, false);
  }
}
