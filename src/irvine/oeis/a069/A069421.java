package irvine.oeis.a069;

import irvine.oeis.base.GridCrossingCounts;
import irvine.oeis.base.GridCrossingSequence;

/**
 * A069421 Number of 7 X n binary arrays with a path of adjacent 1's and no path of adjacent 0's from top row to bottom row.
 * @author Gregory Morse
 */
public class A069421 extends GridCrossingSequence {

  /** Construct the sequence. */
  public A069421() {
    super(1, 7, true, GridCrossingCounts.Mode.ONLY_ONES, false);
  }
}
