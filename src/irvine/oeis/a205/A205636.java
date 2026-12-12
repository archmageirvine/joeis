package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205636
 * @author Gregory Morse
 */
public class A205636 extends ArraySelector {

  /** Construct the sequence. */
  public A205636() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.CROSS_EQUAL), 1, 1, n -> new int[] {n, 2}, true);
  }
}
