package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205638
 * @author Gregory Morse
 */
public class A205638 extends ArraySelector {

  /** Construct the sequence. */
  public A205638() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.CROSS_EQUAL), 1, 1, n -> new int[] {n, 4}, true);
  }
}
