package irvine.oeis.a069;

import irvine.oeis.base.GridCrossingCounts;
import irvine.oeis.base.GridCrossingSequence;

/**
 * A069410 Half the number of n X 10 binary arrays with a path of adjacent 1's and a path of adjacent 0's from top row to bottom row.
 * @author Gregory Morse
 */
public class A069410 extends GridCrossingSequence {

  /** Construct the sequence. */
  public A069410() {
    super(1, 10, false, GridCrossingCounts.Mode.BOTH, true);
  }
}
