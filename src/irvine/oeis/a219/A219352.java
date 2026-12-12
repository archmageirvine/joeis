package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219352 Number of nX6 arrays of the minimum value of corresponding elements and their horizontal, vertical, diagonal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and columns, 0..1 nX6 array.
 * @author Gregory Morse
 */
public class A219352 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219352() {
    super(6, 2, Directions.KING, true, true, false);
  }
}
