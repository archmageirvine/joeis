package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.SortedLocalMinimumImageTable;

/**
 * A220028 Number of n X n arrays of the minimum value of corresponding elements and their horizontal or diagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..1 n X n array.
 * @author Gregory Morse
 */
public class A220028 extends LambdaSequence {

  /** Construct the sequence. */
  public A220028() {
    super(1, n -> SortedLocalMinimumImageTable.count(Math.toIntExact(n), Math.toIntExact(n), 2, Directions.HORIZONTAL_ANTIDIAGONAL, true, false, true));
  }
}
