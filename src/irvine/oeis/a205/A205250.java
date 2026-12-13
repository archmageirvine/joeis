package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205250 Number of (n+1) X 4 0..1 arrays with the number of clockwise edge increases in every 2 X 2 subblock the same.
 * @author Gregory Morse
 */
public class A205250 extends ArraySelector {

  /** Construct the sequence. */
  public A205250() {
    super(1, new ClockwiseBlockArray(2, ClockwiseBlockArray.Rule.CONSTANT), 1, 1, n -> new int[] {n, 3}, true);
  }
}
