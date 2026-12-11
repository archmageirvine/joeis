package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219690 Number of 6Xn arrays of the minimum value of corresponding elements and their horizontal, vertical or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..2 6Xn array.
 * @author Gregory Morse
 */
public class A219690 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219690() {
    super(6, 3, Directions.VERTICAL_ANTIDIAGONAL, false, true, false);
  }
}
