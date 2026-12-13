package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205938
 * @author Gregory Morse
 */
public class A205938 extends ArraySelector {

  /** Construct the sequence. */
  public A205938() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.CROSS_DIFFERENT), 1, 1, n -> new int[] {n, 2}, true);
  }
}
