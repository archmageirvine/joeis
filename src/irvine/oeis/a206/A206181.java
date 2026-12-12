package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206181
 * @author Gregory Morse
 */
public class A206181 extends ArraySelector {

  /** Construct the sequence. */
  public A206181() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.HORIZONTAL_VERTICAL_EQUAL), 1, 1, n -> new int[] {n, n}, true);
  }
}
