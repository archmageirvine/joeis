package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205369 Number of (n+1) X 8 0..3 arrays with the number of clockwise edge increases in every 2 X 2 subblock the same.
 * @author Gregory Morse
 */
public class A205369 extends ArraySelector {

  /** Construct the sequence. */
  public A205369() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.CONSTANT), 1, 1, n -> new int[] {n, 7}, true);
  }
}
