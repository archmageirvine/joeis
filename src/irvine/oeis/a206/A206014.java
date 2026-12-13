package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206014 Number of (n+1) X 2 0..3 arrays with the number of clockwise edge increases in every 2 X 2 subblock unequal to the number of counterclockwise edge increases.
 * @author Gregory Morse
 */
public class A206014 extends ArraySelector {

  /** Construct the sequence. */
  public A206014() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.UNBALANCED), 1, 1, n -> new int[] {n, 1}, true);
  }
}
