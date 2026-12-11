package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219524 Number of 7Xn arrays of the minimum value of corresponding elements and their horizontal, diagonal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and columns, 0..1 7Xn array.
 * @author Gregory Morse
 */
public class A219524 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219524() {
    super(7, 2, Directions.VERTICAL_BOTH_DIAGONALS, true, true, false);
  }
}
