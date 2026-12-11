package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219855 Number of 4Xn arrays of the minimum value of corresponding elements and their horizontal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..2 4Xn array.
 * @author Gregory Morse
 */
public class A219855 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219855() {
    super(4, 3, Directions.VERTICAL_ONLY_ANTIDIAGONAL, false, true, false);
  }
}
