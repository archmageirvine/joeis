package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206183
 * @author Gregory Morse
 */
public class A206183 extends ArraySelector {

  /** Construct the sequence. */
  public A206183() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.HORIZONTAL_VERTICAL_EQUAL), 1, 1, n -> new int[] {n, 3}, true);
  }
}
