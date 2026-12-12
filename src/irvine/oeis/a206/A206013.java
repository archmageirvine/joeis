package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206013
 * @author Gregory Morse
 */
public class A206013 extends ArraySelector {

  /** Construct the sequence. */
  public A206013() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.UNBALANCED), 1, 1, n -> new int[] {n, n}, true);
  }
}
