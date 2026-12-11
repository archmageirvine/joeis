package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219688 Number of 4Xn arrays of the minimum value of corresponding elements and their horizontal, vertical or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..2 4Xn array.
 * @author Gregory Morse
 */
public class A219688 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219688() {
    super(4, 3, Directions.VERTICAL_ANTIDIAGONAL, false, true, false);
  }
}
