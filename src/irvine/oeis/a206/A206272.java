package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206272
 * @author Gregory Morse
 */
public class A206272 extends ArraySelector {

  /** Construct the sequence. */
  public A206272() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.CROSS_DIFFERENT), 1, 1, n -> new int[] {n, 3}, true);
  }
}
