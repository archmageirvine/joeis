package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205252 Number of (n+1)X6 0..1 arrays with the number of clockwise edge increases in every 2X2 subblock the same.
 * @author Gregory Morse
 */
public class A205252 extends ArraySelector {

  /** Construct the sequence. */
  public A205252() {
    super(1, new ClockwiseBlockArray(2, ClockwiseBlockArray.Rule.CONSTANT), 1, 1, n -> new int[] {n, 5}, true);
  }
}
