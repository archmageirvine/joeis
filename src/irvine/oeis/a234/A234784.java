package irvine.oeis.a234;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234784
 * @author Gregory Morse
 */
public class A234784 extends ArraySelector {

  /** Construct the sequence. */
  public A234784() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.BALANCED_UNEQUAL), 1, 1, n -> new int[] {n, 6}, true);
  }
}
