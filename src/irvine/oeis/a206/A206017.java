package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206017
 * @author Gregory Morse
 */
public class A206017 extends ArraySelector {

  /** Construct the sequence. */
  public A206017() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.UNBALANCED), 1, 1, n -> new int[] {n, 4}, true);
  }
}
