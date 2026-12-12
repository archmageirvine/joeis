package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206274
 * @author Gregory Morse
 */
public class A206274 extends ArraySelector {

  /** Construct the sequence. */
  public A206274() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.CROSS_DIFFERENT), 1, 1, n -> new int[] {n, 5}, true);
  }
}
