package irvine.oeis.a069;

import irvine.oeis.base.GridCrossingCounts;
import irvine.oeis.base.GridCrossingSequence;

/**
 * A069435 Half the number of 9 X n binary arrays with no path of adjacent 1's or adjacent 0's from top row to bottom row.
 * @author Gregory Morse
 */
public class A069435 extends GridCrossingSequence {

  /** Construct the sequence. */
  public A069435() {
    super(1, 9, true, GridCrossingCounts.Mode.NEITHER, true);
  }
}
