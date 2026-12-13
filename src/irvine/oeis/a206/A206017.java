package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206017 Number of (n+1) X 5 0..3 arrays with the number of clockwise edge increases in every 2 X 2 subblock unequal to the number of counterclockwise edge increases.
 * @author Gregory Morse
 */
public class A206017 extends ArraySelector {

  /** Construct the sequence. */
  public A206017() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.UNBALANCED), 1, 1, n -> new int[] {n, 4}, true);
  }
}
