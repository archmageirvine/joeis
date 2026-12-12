package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219624 Number of nX5 arrays of the minimum value of corresponding elements and their horizontal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and columns, 0..2 nX5 array.
 * @author Gregory Morse
 */
public class A219624 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219624() {
    super(5, 3, Directions.HORIZONTAL_ANTIDIAGONAL, true, true, false);
  }
}
