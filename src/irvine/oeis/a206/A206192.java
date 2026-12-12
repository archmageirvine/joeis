package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206192
 * @author Gregory Morse
 */
public class A206192 extends ArraySelector {

  /** Construct the sequence. */
  public A206192() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.TWO), 1, 1, n -> new int[] {n, 3}, true);
  }
}
