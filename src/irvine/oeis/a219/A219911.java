package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219911 Number of nX4 arrays of the minimum value of corresponding elements and their horizontal, vertical, diagonal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..2 nX4 array.
 * @author Gregory Morse
 */
public class A219911 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219911() {
    super(4, 3, Directions.KING, true, false, false);
  }
}
