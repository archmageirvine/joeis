package irvine.oeis.a208;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208488
 * @author Gregory Morse
 */
public class A208488 extends ArraySelector {

  /** Construct the sequence. */
  public A208488() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.BALANCED), 1, 1, n -> new int[] {n, 4}, true);
  }
}
