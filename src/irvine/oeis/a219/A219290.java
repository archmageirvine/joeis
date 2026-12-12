package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageSequence;

/**
 * A219290 Number of nX7 arrays of the minimum value of corresponding elements and their horizontal or vertical neighbors in a random, but sorted with lexicographically nondecreasing rows and columns, 0..1 nX7 array.
 * @author Gregory Morse
 */
public class A219290 extends SortedLocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219290() {
    super(7, 2, Directions.VERTICAL, true, true, false);
  }
}
