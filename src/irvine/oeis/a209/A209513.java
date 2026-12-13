package irvine.oeis.a209;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209513 Number of (n+1) X 5 0..2 arrays with the number of clockwise edge increases in every 2 X 2 subblock equal to the number of counterclockwise edge increases.
 * @author Gregory Morse
 */
public class A209513 extends ArraySelector {

  /** Construct the sequence. */
  public A209513() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.BALANCED), 1, 1, n -> new int[] {n, 4}, true);
  }
}
