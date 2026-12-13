package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205730 Number of (n+1) X 3 0..2 arrays with every 2 X 2 subblock having the same number of clockwise edge increases as its horizontal neighbors and no 2 X 2 subblock having the same number of counterclockwise edge increases as its vertical neighbors.
 * @author Gregory Morse
 */
public class A205730 extends ArraySelector {

  /** Construct the sequence. */
  public A205730() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.HORIZONTAL_EQUAL), 1, 1, n -> new int[] {n, 2}, true);
  }
}
