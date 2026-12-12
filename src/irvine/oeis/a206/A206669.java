package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206669
 * @author Gregory Morse
 */
public class A206669 extends ArraySelector {

  /** Construct the sequence. */
  public A206669() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.HORIZONTAL_VERTICAL_DIFFERENT), 1, 1, n -> new int[] {n, n}, true);
  }
}
