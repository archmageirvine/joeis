package irvine.oeis.a369;

import irvine.oeis.base.GridCrossingArray;
import irvine.oeis.base.GridCrossingCounts;

/**
 * A369892 Array read by antidiagonals: T(m, n) is the number of m X n binary arrays with a path of adjacent 1's from top row to bottom row using only left, right, and downward steps.
 * @author Gregory Morse
 */
public class A369892 extends GridCrossingArray {

  /** Construct the sequence. */
  public A369892() {
    super(GridCrossingCounts.Mode.DOWNWARD);
  }
}
