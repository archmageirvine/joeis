package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.SortedLocalMinimumImageTable;

/**
 * A219497 Number of n X n arrays of the minimum value of corresponding elements and their horizontal or vertical neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..1 n X n array.
 * @author Gregory Morse
 */
public class A219497 extends LambdaSequence {

  /** Construct the sequence. */
  public A219497() {
    super(1, n -> SortedLocalMinimumImageTable.count(Math.toIntExact(n), Math.toIntExact(n), 2, Directions.VERTICAL, true, false, false));
  }
}
