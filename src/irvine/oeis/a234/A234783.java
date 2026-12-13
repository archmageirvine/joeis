package irvine.oeis.a234;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234783
 * @author Gregory Morse
 */
public class A234783 extends ArraySelector {

  /** Construct the sequence. */
  public A234783() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.BALANCED_UNEQUAL), 1, 1, n -> new int[] {n, 5}, true);
  }
}
