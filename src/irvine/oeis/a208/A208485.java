package irvine.oeis.a208;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208485
 * @author Gregory Morse
 */
public class A208485 extends ArraySelector {

  /** Construct the sequence. */
  public A208485() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.BALANCED), 1, 1, n -> new int[] {n, 1}, true);
  }
}
