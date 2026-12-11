package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219772 Number of nX7 arrays of the minimum value of corresponding elements and their horizontal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and columns, 0..1 nX7 array.
 * @author Gregory Morse
 */
public class A219772 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219772() {
    super(7, 2, Directions.HORIZONTAL_ANTIDIAGONAL, true, true, false);
  }
}
