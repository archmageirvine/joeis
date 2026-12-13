package irvine.oeis.a208;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208486
 * @author Gregory Morse
 */
public class A208486 extends ArraySelector {

  /** Construct the sequence. */
  public A208486() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.BALANCED), 1, 1, n -> new int[] {n, 2}, true);
  }
}
