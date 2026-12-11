package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219912 Number of nX5 arrays of the minimum value of corresponding elements and their horizontal, vertical, diagonal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..2 nX5 array.
 * @author Gregory Morse
 */
public class A219912 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219912() {
    super(5, 3, Directions.KING, true, false, false);
  }
}
