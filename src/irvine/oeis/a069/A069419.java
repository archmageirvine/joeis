package irvine.oeis.a069;

import irvine.oeis.base.GridCrossingCounts;
import irvine.oeis.base.GridCrossingSequence;

/**
 * A069419 Number of 5 X n binary arrays with a path of adjacent 1's and no path of adjacent 0's from top row to bottom row.
 * @author Gregory Morse
 */
public class A069419 extends GridCrossingSequence {

  /** Construct the sequence. */
  public A069419() {
    super(1, 5, true, GridCrossingCounts.Mode.ONLY_ONES, false);
  }
}
