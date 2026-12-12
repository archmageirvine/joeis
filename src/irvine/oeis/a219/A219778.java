package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219778 Number of 7Xn arrays of the minimum value of corresponding elements and their horizontal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and columns, 0..1 7Xn array.
 * @author Gregory Morse
 */
public class A219778 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219778() {
    super(7, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, true, false);
  }
}
