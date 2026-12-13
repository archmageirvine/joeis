package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206193 Number of (n+1)X5 0..3 arrays with the number of clockwise edge increases in every 2X2 subblock equal to two.
 * @author Gregory Morse
 */
public class A206193 extends ArraySelector {

  /** Construct the sequence. */
  public A206193() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.TWO), 1, 1, n -> new int[] {n, 4}, true);
  }
}
