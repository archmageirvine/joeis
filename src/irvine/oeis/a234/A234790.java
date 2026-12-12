package irvine.oeis.a234;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234790
 * @author Gregory Morse
 */
public class A234790 extends ArraySelector {

  /** Construct the sequence. */
  public A234790() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.AT_MOST_REVERSE), 1, 1, n -> new int[] {n, 2}, true);
  }
}
