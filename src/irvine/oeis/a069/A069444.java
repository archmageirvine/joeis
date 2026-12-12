package irvine.oeis.a069;

import irvine.oeis.base.GridCrossingCounts;
import irvine.oeis.base.GridCrossingSequence;

/**
 * A069444 Half the number of n X 6 binary arrays with no path of adjacent 1's or adjacent 0's from top row to bottom row.
 * @author Gregory Morse
 */
public class A069444 extends GridCrossingSequence {

  /** Construct the sequence. */
  public A069444() {
    super(2, 6, false, GridCrossingCounts.Mode.NEITHER, true);
  }
}
