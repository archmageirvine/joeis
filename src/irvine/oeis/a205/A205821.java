package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205821 Number of (n+1) X 7 0..2 arrays with the number of clockwise edge increases in every 2 X 2 subblock unequal to the number of counterclockwise edge increases.
 * @author Gregory Morse
 */
public class A205821 extends ArraySelector {

  /** Construct the sequence. */
  public A205821() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.UNBALANCED), 1, 1, n -> new int[] {n, 6}, true);
  }
}
