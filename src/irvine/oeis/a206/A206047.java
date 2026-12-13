package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206047 Number of (n+1) X 2 0..2 arrays with the number of clockwise edge increases in every 2 X 2 subblock equal to one.
 * @author Gregory Morse
 */
public class A206047 extends ArraySelector {

  /** Construct the sequence. */
  public A206047() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.ONE), 1, 1, n -> new int[] {n, 1}, true);
  }
}
