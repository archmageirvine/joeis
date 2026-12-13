package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206672 Number of (n+1) X 5 0..2 arrays with no 2 X 2 subblock having the same number of clockwise edge increases as its horizontal neighbors or the same number of counterclockwise edge increases as its vertical neighbors.
 * @author Gregory Morse
 */
public class A206672 extends ArraySelector {

  /** Construct the sequence. */
  public A206672() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.HORIZONTAL_VERTICAL_DIFFERENT), 1, 1, n -> new int[] {n, 4}, true);
  }
}
