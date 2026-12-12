package irvine.oeis.a069;

import irvine.oeis.base.GridCrossingCounts;
import irvine.oeis.base.GridCrossingSequence;

/**
 * A069449 Half the number of 4 X n binary arrays with no path of adjacent 1's or adjacent 0's from top to bottom or side to side.
 * @author Gregory Morse
 */
public class A069449 extends GridCrossingSequence {

  /** Construct the sequence. */
  public A069449() {
    super(2, 4, true, GridCrossingCounts.Mode.NEITHER_AXIS, true);
  }
}
