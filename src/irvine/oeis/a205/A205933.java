package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205933 Number of (n+1)X7 0..3 arrays with the number of clockwise edge increases in 2X2 subblocks nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A205933 extends ArraySelector {

  /** Construct the sequence. */
  public A205933() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.MONOTONE), 1, 1, n -> new int[] {n, 6}, true);
  }
}
