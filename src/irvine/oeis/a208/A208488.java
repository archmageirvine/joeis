package irvine.oeis.a208;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208488 Number of (n+1) X 5 0..3 arrays with the number of clockwise edge increases in every 2 X 2 subblock equal to the number of counterclockwise edge increases.
 * @author Gregory Morse
 */
public class A208488 extends ArraySelector {

  /** Construct the sequence. */
  public A208488() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.BALANCED), 1, 1, n -> new int[] {n, 4}, true);
  }
}
