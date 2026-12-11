package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SortedLocalMinimumImageTable;

/**
 * A219502 T(n,k)=Number of nXk arrays of the minimum value of corresponding elements and their horizontal or vertical neighbors in a random, but sorted with lexicographically nondecreasing rows and nonincreasing columns, 0..1 nXk array.
 * @author Gregory Morse
 */
public class A219502 extends SortedLocalMinimumImageTable {

  /** Construct the sequence. */
  public A219502() {
    super(2, Directions.VERTICAL, true, false, false);
  }
}
