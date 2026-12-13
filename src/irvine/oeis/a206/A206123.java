package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206123 Number of (n+1)X4 0..2 arrays with every 2X2 subblock having nonzero determinant and having the same number of clockwise edge increases as its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A206123 extends ArraySelector {

  /** Construct the sequence. */
  public A206123() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.CONSTANT_NONSINGULAR), 1, 1, n -> new int[] {n, 3}, true);
  }
}
