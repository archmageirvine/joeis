package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205940 Number of (n+1) X 5 0..3 arrays with no 2 X 2 subblock having the number of clockwise edge increases equal to the number of counterclockwise edge increases in its adjacent leftward or upward neighbors.
 * @author Gregory Morse
 */
public class A205940 extends ArraySelector {

  /** Construct the sequence. */
  public A205940() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.CROSS_DIFFERENT), 1, 1, n -> new int[] {n, 4}, true);
  }
}
