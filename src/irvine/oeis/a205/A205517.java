package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205517 Number of (n+1) X 6 0..2 arrays with the number of clockwise edge increases in every 2 X 2 subblock differing from each horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A205517 extends ArraySelector {

  /** Construct the sequence. */
  public A205517() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.NEIGHBOR_DIFFERENT), 1, 1, n -> new int[] {n, 5}, true);
  }
}
