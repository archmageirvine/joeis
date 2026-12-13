package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205930 Number of (n+1)X4 0..3 arrays with the number of clockwise edge increases in 2X2 subblocks nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A205930 extends ArraySelector {

  /** Construct the sequence. */
  public A205930() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.MONOTONE), 1, 1, n -> new int[] {n, 3}, true);
  }
}
