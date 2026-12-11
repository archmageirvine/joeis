package irvine.oeis.a069;

import irvine.oeis.base.GridCrossingCounts;
import irvine.oeis.base.GridCrossingSequence;

/**
 * A069398 Half the number of 5 X n binary arrays with a path of adjacent 1's and a path of adjacent 0's from top row to bottom row.
 * @author Gregory Morse
 */
public class A069398 extends GridCrossingSequence {

  /** Construct the sequence. */
  public A069398() {
    super(2, 5, true, GridCrossingCounts.Mode.BOTH, true);
  }
}
