package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219296 Number of nX5 arrays of the minimum value of corresponding elements and their horizontal, vertical or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and columns, 0..2 nX5 array.
 * @author Gregory Morse
 */
public class A219296 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219296() {
    super(5, 3, Directions.VERTICAL_ANTIDIAGONAL, true, true, false);
  }
}
