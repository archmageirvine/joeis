package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205939
 * @author Gregory Morse
 */
public class A205939 extends ArraySelector {

  /** Construct the sequence. */
  public A205939() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.CROSS_DIFFERENT), 1, 1, n -> new int[] {n, 3}, true);
  }
}
