package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219518 Number of nX7 arrays of the minimum value of corresponding elements and their horizontal, diagonal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and columns, 0..1 nX7 array.
 * @author Gregory Morse
 */
public class A219518 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219518() {
    super(7, 2, Directions.DIAGONAL_ANTIDIAGONAL, true, true, false);
  }
}
