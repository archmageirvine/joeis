package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206018
 * @author Gregory Morse
 */
public class A206018 extends ArraySelector {

  /** Construct the sequence. */
  public A206018() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.UNBALANCED), 1, 1, n -> new int[] {n, 5}, true);
  }
}
