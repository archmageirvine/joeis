package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219523 Number of 6Xn arrays of the minimum value of corresponding elements and their horizontal, diagonal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and columns, 0..1 6Xn array.
 * @author Gregory Morse
 */
public class A219523 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219523() {
    super(6, 2, Directions.VERTICAL_BOTH_DIAGONALS, true, true, false);
  }
}
