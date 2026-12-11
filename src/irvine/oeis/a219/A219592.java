package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219592 Number of nX5 arrays of the minimum value of corresponding elements and their horizontal or vertical neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..2 nX5 array.
 * @author Gregory Morse
 */
public class A219592 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219592() {
    super(5, 3, Directions.VERTICAL, true, false, false);
  }
}
