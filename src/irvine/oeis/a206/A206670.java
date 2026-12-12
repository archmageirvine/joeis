package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206670
 * @author Gregory Morse
 */
public class A206670 extends ArraySelector {

  /** Construct the sequence. */
  public A206670() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.HORIZONTAL_VERTICAL_DIFFERENT), 1, 1, n -> new int[] {n, 2}, true);
  }
}
