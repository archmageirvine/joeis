package irvine.oeis.a069;

import irvine.oeis.base.GridCrossingCounts;
import irvine.oeis.base.GridCrossingSequence;

/**
 * A069445 Half the number of n X 7 binary arrays with no path of adjacent 1's or adjacent 0's from top row to bottom row.
 * @author Gregory Morse
 */
public class A069445 extends GridCrossingSequence {

  /** Construct the sequence. */
  public A069445() {
    super(2, 7, false, GridCrossingCounts.Mode.NEITHER, true);
  }
}
