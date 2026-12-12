package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219913 Number of n X 6 arrays of the minimum value of corresponding elements and their horizontal, vertical, diagonal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..2 n X 6 array.
 * @author Gregory Morse
 */
public class A219913 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219913() {
    super(6, 3, Directions.KING, true, false, false);
  }
}
