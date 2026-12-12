package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206193
 * @author Gregory Morse
 */
public class A206193 extends ArraySelector {

  /** Construct the sequence. */
  public A206193() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.TWO), 1, 1, n -> new int[] {n, 4}, true);
  }
}
