package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205512 Number of (n+1)X(n+1) 0..2 arrays with the number of clockwise edge increases in every 2X2 subblock differing from each horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A205512 extends ArraySelector {

  /** Construct the sequence. */
  public A205512() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.NEIGHBOR_DIFFERENT), 1, 1, n -> new int[] {n, n}, true);
  }
}
