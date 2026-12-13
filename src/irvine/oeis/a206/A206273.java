package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206273 Number of (n+1) X 5 0..2 arrays with no 2 X 2 subblock having the number of clockwise edge increases equal to the number of counterclockwise edge increases in its adjacent leftward or upward neighbors.
 * @author Gregory Morse
 */
public class A206273 extends ArraySelector {

  /** Construct the sequence. */
  public A206273() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.CROSS_DIFFERENT), 1, 1, n -> new int[] {n, 4}, true);
  }
}
