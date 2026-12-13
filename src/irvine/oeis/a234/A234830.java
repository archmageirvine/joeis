package irvine.oeis.a234;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234830
 * @author Gregory Morse
 */
public class A234830 extends ArraySelector {

  /** Construct the sequence. */
  public A234830() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.AT_MOST_REVERSE), 1, 1, n -> new int[] {n, 6}, true);
  }
}
