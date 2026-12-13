package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205738
 * @author Gregory Morse
 */
public class A205738 extends ArraySelector {

  /** Construct the sequence. */
  public A205738() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.HORIZONTAL_EQUAL), 1, 1, n -> new int[] {2, n}, true);
  }
}
