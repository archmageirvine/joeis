package irvine.oeis.a069;

import irvine.oeis.base.GridCrossingCounts;
import irvine.oeis.base.GridCrossingSequence;

/**
 * A069418 Number of 4 X n binary arrays with a path of adjacent 1's and no path of adjacent 0's from top row to bottom row.
 * @author Gregory Morse
 */
public class A069418 extends GridCrossingSequence {

  /** Construct the sequence. */
  public A069418() {
    super(1, 4, true, GridCrossingCounts.Mode.ONLY_ONES, false);
  }
}
