package irvine.oeis.a234;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234791 Number of (n+1)X(3+1) 0..3 arrays with each 2X2 subblock having the number of clockwise edge increases less than or equal to the number of counterclockwise edge increases.
 * @author Gregory Morse
 */
public class A234791 extends ArraySelector {

  /** Construct the sequence. */
  public A234791() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.AT_MOST_REVERSE), 1, 1, n -> new int[] {n, 3}, true);
  }
}
