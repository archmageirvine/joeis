package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206273
 * @author Gregory Morse
 */
public class A206273 extends ArraySelector {

  /** Construct the sequence. */
  public A206273() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.CROSS_DIFFERENT), 1, 1, n -> new int[] {n, 4}, true);
  }
}
