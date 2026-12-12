package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219776 Number of 5Xn arrays of the minimum value of corresponding elements and their horizontal or antidiagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and columns, 0..1 5Xn array.
 * @author Gregory Morse
 */
public class A219776 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219776() {
    super(5, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, true, false);
  }
}
