package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageTable;

/**
 * A220032 T(n,k)=Number of nXk arrays of the minimum value of corresponding elements and their horizontal or diagonal neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..1 nXk array.
 * @author Gregory Morse
 */
public class A220032 extends SortedLocalMinimumImageTable {

  /** Construct the sequence. */
  public A220032() {
    super(2, Directions.HORIZONTAL_ANTIDIAGONAL, true, false, true);
  }
}
