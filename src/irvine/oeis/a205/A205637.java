package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205637 Number of (n+1)X4 0..3 arrays with every 2 X 2 subblock having the number of clockwise edge increases equal to the number of counterclockwise edge increases in its adjacent leftward and upward neighbors.
 * @author Gregory Morse
 */
public class A205637 extends ArraySelector {

  /** Construct the sequence. */
  public A205637() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.CROSS_EQUAL), 1, 1, n -> new int[] {n, 3}, true);
  }
}
