package irvine.oeis.a069;

import irvine.oeis.base.GridCrossingCounts;
import irvine.oeis.base.GridCrossingSequence;

/**
 * A069412 Half the number of n X 12 binary arrays with a path of adjacent 1's and a path of adjacent 0's from top row to bottom row.
 * @author Gregory Morse
 */
public class A069412 extends GridCrossingSequence {

  /** Construct the sequence. */
  public A069412() {
    super(1, 12, false, GridCrossingCounts.Mode.BOTH, true);
  }
}
