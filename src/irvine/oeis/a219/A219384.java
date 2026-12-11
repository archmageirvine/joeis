package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219384 Number of 4Xn arrays of the minimum value of corresponding elements and their horizontal, diagonal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and columns, 0..2 4Xn array.
 * @author Gregory Morse
 */
public class A219384 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219384() {
    super(4, 3, Directions.VERTICAL_BOTH_DIAGONALS, true, true, false);
  }
}
