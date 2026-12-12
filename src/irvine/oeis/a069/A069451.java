package irvine.oeis.a069;

import irvine.oeis.base.GridCrossingCounts;
import irvine.oeis.base.GridCrossingSequence;

/**
 * A069451 Half the number of 6 X n binary arrays with no path of adjacent 1's or adjacent 0's from top to bottom or side to side.
 * @author Gregory Morse
 */
public class A069451 extends GridCrossingSequence {

  /** Construct the sequence. */
  public A069451() {
    super(2, 6, true, GridCrossingCounts.Mode.NEITHER_AXIS, true);
  }
}
