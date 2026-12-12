package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219777 Number of 6Xn arrays of the minimum value of corresponding elements and their horizontal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and columns, 0..1 6Xn array.
 * @author Gregory Morse
 */
public class A219777 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219777() {
    super(6, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, true, false);
  }
}
