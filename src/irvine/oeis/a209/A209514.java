package irvine.oeis.a209;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209514 Number of (n+1) X 6 0..2 arrays with the number of clockwise edge increases in every 2 X 2 subblock equal to the number of counterclockwise edge increases.
 * @author Gregory Morse
 */
public class A209514 extends ArraySelector {

  /** Construct the sequence. */
  public A209514() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.BALANCED), 1, 1, n -> new int[] {n, 5}, true);
  }
}
