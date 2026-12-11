package irvine.oeis.a069;

import irvine.oeis.base.GridCrossingCounts;
import irvine.oeis.base.GridCrossingSequence;

/**
 * A069401 Half the number of 8 X n binary arrays with a path of adjacent 1's and a path of adjacent 0's from top row to bottom row.
 * @author Gregory Morse
 */
public class A069401 extends GridCrossingSequence {

  /** Construct the sequence. */
  public A069401() {
    super(2, 8, true, GridCrossingCounts.Mode.BOTH, true);
  }
}
