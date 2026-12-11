package irvine.oeis.a069;

import irvine.oeis.base.GridCrossingCounts;
import irvine.oeis.base.GridCrossingSequence;

/**
 * A069415 Half the number of n X 15 binary arrays with a path of adjacent 1's and a path of adjacent 0's from top row to bottom row.
 * @author Gregory Morse
 */
public class A069415 extends GridCrossingSequence {

  /** Construct the sequence. */
  public A069415() {
    super(1, 15, false, GridCrossingCounts.Mode.BOTH, true);
  }
}
