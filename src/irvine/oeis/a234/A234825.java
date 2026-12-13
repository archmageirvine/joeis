package irvine.oeis.a234;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234825 Number of (n+1) X (1+1) 0..2 arrays with each 2 X 2 subblock having the number of clockwise edge increases less than or equal to the number of counterclockwise edge increases.
 * @author Gregory Morse
 */
public class A234825 extends ArraySelector {

  /** Construct the sequence. */
  public A234825() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.AT_MOST_REVERSE), 1, 1, n -> new int[] {n, 1}, true);
  }
}
