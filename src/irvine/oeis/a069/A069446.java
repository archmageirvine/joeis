package irvine.oeis.a069;

import irvine.oeis.base.GridCrossingCounts;
import irvine.oeis.base.GridCrossingSequence;

/**
 * A069446 Half the number of n X 8 binary arrays with no path of adjacent 1's or adjacent 0's from top row to bottom row.
 * @author Gregory Morse
 */
public class A069446 extends GridCrossingSequence {

  /** Construct the sequence. */
  public A069446() {
    super(2, 8, false, GridCrossingCounts.Mode.NEITHER, true);
  }
}
