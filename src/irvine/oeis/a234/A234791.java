package irvine.oeis.a234;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234791
 * @author Gregory Morse
 */
public class A234791 extends ArraySelector {

  /** Construct the sequence. */
  public A234791() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.AT_MOST_REVERSE), 1, 1, n -> new int[] {n, 3}, true);
  }
}
