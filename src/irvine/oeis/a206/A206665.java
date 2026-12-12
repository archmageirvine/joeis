package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206665
 * @author Gregory Morse
 */
public class A206665 extends ArraySelector {

  /** Construct the sequence. */
  public A206665() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.CROSS_EQUAL), 1, 1, n -> new int[] {n, 5}, true);
  }
}
