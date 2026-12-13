package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206271
 * @author Gregory Morse
 */
public class A206271 extends ArraySelector {

  /** Construct the sequence. */
  public A206271() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.CROSS_DIFFERENT), 1, 1, n -> new int[] {n, 2}, true);
  }
}
