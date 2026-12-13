package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205952
 * @author Gregory Morse
 */
public class A205952 extends ArraySelector {

  /** Construct the sequence. */
  public A205952() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.HORIZONTAL_VERTICAL_DIFFERENT), 1, 1, n -> new int[] {n, 5}, true);
  }
}
