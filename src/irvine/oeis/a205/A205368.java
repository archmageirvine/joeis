package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205368 Number of (n+1) X 7 0..3 arrays with the number of clockwise edge increases in every 2 X 2 subblock the same.
 * @author Gregory Morse
 */
public class A205368 extends ArraySelector {

  /** Construct the sequence. */
  public A205368() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.CONSTANT), 1, 1, n -> new int[] {n, 6}, true);
  }
}
