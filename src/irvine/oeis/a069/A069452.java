package irvine.oeis.a069;

import irvine.oeis.base.GridCrossingCounts;
import irvine.oeis.base.GridCrossingSequence;

/**
 * A069452 Half the number of 7 X n binary arrays with no path of adjacent 1's or adjacent 0's from top to bottom or side to side.
 * @author Gregory Morse
 */
public class A069452 extends GridCrossingSequence {

  /** Construct the sequence. */
  public A069452() {
    super(2, 7, true, GridCrossingCounts.Mode.NEITHER_AXIS, true);
  }
}
