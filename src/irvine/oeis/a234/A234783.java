package irvine.oeis.a234;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234783 Number of (n+1)X(5+1) 0..3 arrays with no adjacent elements equal and with each 2X2 subblock having the number of clockwise edge increases equal to the number of counterclockwise edge increases.
 * @author Gregory Morse
 */
public class A234783 extends ArraySelector {

  /** Construct the sequence. */
  public A234783() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.BALANCED_UNEQUAL), 1, 1, n -> new int[] {n, 5}, true);
  }
}
