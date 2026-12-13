package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205767 Number of (n+1)X8 0..3 arrays with every 2X2 subblock having nonzero determinant and having the same number of clockwise edge increases as its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A205767 extends ArraySelector {

  /** Construct the sequence. */
  public A205767() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.CONSTANT_NONSINGULAR), 1, 1, n -> new int[] {n, 7}, true);
  }
}
