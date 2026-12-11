package irvine.oeis.a069;

import irvine.oeis.base.GridCrossingCounts;
import irvine.oeis.base.GridCrossingSequence;

/**
 * A069450 Half the number of 5 X n binary arrays with no path of adjacent 1's or adjacent 0's from top to bottom or side to side.
 * @author Gregory Morse
 */
public class A069450 extends GridCrossingSequence {

  /** Construct the sequence. */
  public A069450() {
    super(2, 5, true, GridCrossingCounts.Mode.NEITHER_AXIS, true);
  }
}
