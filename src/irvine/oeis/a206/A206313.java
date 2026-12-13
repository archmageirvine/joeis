package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206313
 * @author Gregory Morse
 */
public class A206313 extends ArraySelector {

  /** Construct the sequence. */
  public A206313() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.TWO_NONSINGULAR), 1, 1, n -> new int[] {n, 3}, true);
  }
}
