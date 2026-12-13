package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206127
 * @author Gregory Morse
 */
public class A206127 extends ArraySelector {

  /** Construct the sequence. */
  public A206127() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.CONSTANT_NONSINGULAR), 1, 1, n -> new int[] {n, 7}, true);
  }
}
