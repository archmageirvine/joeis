package irvine.oeis.a069;

import irvine.oeis.base.GridCrossingCounts;
import irvine.oeis.base.GridCrossingSequence;

/**
 * A069447 Half the number of n X 9 binary arrays with no path of adjacent 1's or adjacent 0's from top row to bottom row.
 * @author Gregory Morse
 */
public class A069447 extends GridCrossingSequence {

  /** Construct the sequence. */
  public A069447() {
    super(2, 9, false, GridCrossingCounts.Mode.NEITHER, true);
  }
}
