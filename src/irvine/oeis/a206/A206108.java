package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206108 Number of (n+1) X 8 0..3 arrays with the number of clockwise edge increases in 2 X 2 subblocks nondecreasing, and counterclockwise edge increases nonincreasing, rightwards and downwards.
 * @author Gregory Morse
 */
public class A206108 extends ArraySelector {

  /** Construct the sequence. */
  public A206108() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.MONOTONE_BOTH), 1, 1, n -> new int[] {n, 7}, true);
  }
}
