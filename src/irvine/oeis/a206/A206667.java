package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206667 Number of (n+1) X 8 0..2 arrays with every 2 X 2 subblock having the number of clockwise edge increases equal to the number of counterclockwise edge increases in its adjacent leftward and upward neighbors.
 * @author Gregory Morse
 */
public class A206667 extends ArraySelector {

  /** Construct the sequence. */
  public A206667() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.CROSS_EQUAL), 1, 1, n -> new int[] {n, 7}, true);
  }
}
