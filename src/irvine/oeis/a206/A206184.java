package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206184
 * @author Gregory Morse
 */
public class A206184 extends ArraySelector {

  /** Construct the sequence. */
  public A206184() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.HORIZONTAL_VERTICAL_EQUAL), 1, 1, n -> new int[] {n, 4}, true);
  }
}
