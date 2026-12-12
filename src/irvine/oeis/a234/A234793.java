package irvine.oeis.a234;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234793
 * @author Gregory Morse
 */
public class A234793 extends ArraySelector {

  /** Construct the sequence. */
  public A234793() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.AT_MOST_REVERSE), 1, 1, n -> new int[] {n, 5}, true);
  }
}
