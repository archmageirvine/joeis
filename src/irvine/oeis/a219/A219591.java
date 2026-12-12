package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219591 Number of nX4 arrays of the minimum value of corresponding elements and their horizontal or vertical neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..2 nX4 array.
 * @author Gregory Morse
 */
public class A219591 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219591() {
    super(4, 3, Directions.VERTICAL, true, false, false);
  }
}
