package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219703 Number of nX7 arrays of the minimum value of corresponding elements and their horizontal, vertical or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and columns, 0..1 nX7 array.
 * @author Gregory Morse
 */
public class A219703 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219703() {
    super(7, 2, Directions.VERTICAL_ANTIDIAGONAL, true, true, false);
  }
}
