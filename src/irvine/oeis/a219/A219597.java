package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219597 Number of 4Xn arrays of the minimum value of corresponding elements and their horizontal or vertical neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..2 4Xn array.
 * @author Gregory Morse
 */
public class A219597 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219597() {
    super(4, 3, Directions.VERTICAL, false, true, false);
  }
}
