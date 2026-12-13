package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206190 Number of (n+1) X 2 0..3 arrays with the number of clockwise edge increases in every 2 X 2 subblock equal to two.
 * @author Gregory Morse
 */
public class A206190 extends ArraySelector {

  /** Construct the sequence. */
  public A206190() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.TWO), 1, 1, n -> new int[] {n, 1}, true);
  }
}
