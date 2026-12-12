package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206664
 * @author Gregory Morse
 */
public class A206664 extends ArraySelector {

  /** Construct the sequence. */
  public A206664() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.CROSS_EQUAL), 1, 1, n -> new int[] {n, 4}, true);
  }
}
