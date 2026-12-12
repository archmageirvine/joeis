package irvine.oeis.a069;

import irvine.oeis.base.GridCrossingCounts;
import irvine.oeis.base.GridCrossingSequence;

/**
 * A069400 Half the number of 7 X n binary arrays with a path of adjacent 1's and a path of adjacent 0's from top row to bottom row.
 * @author Gregory Morse
 */
public class A069400 extends GridCrossingSequence {

  /** Construct the sequence. */
  public A069400() {
    super(2, 7, true, GridCrossingCounts.Mode.BOTH, true);
  }
}
