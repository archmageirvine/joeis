package irvine.oeis.a069;

import irvine.oeis.base.GridCrossingCounts;
import irvine.oeis.base.GridCrossingSequence;

/**
 * A069427 Number of n X 7 binary arrays with a path of adjacent 1's and no path of adjacent 0's from top row to bottom row.
 * @author Gregory Morse
 */
public class A069427 extends GridCrossingSequence {

  /** Construct the sequence. */
  public A069427() {
    super(1, 7, false, GridCrossingCounts.Mode.ONLY_ONES, false);
  }
}
