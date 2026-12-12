package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205949
 * @author Gregory Morse
 */
public class A205949 extends ArraySelector {

  /** Construct the sequence. */
  public A205949() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.HORIZONTAL_VERTICAL_DIFFERENT), 1, 1, n -> new int[] {n, 2}, true);
  }
}
