package irvine.oeis.a069;

import irvine.oeis.base.GridCrossingCounts;
import irvine.oeis.base.GridCrossingSequence;

/**
 * A069426 Number of n X 6 binary arrays with a path of adjacent 1's and no path of adjacent 0's from top row to bottom row.
 * @author Gregory Morse
 */
public class A069426 extends GridCrossingSequence {

  /** Construct the sequence. */
  public A069426() {
    super(1, 6, false, GridCrossingCounts.Mode.ONLY_ONES, false);
  }
}
