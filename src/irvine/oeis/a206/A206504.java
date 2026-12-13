package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206504 Number of (n+1)X(n+1) 0..2 arrays with the number of clockwise edge increases in 2X2 subblocks nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A206504 extends ArraySelector {

  /** Construct the sequence. */
  public A206504() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.MONOTONE), 1, 1, n -> new int[] {n, n}, true);
  }
}
