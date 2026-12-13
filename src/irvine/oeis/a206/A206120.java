package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206120
 * @author Gregory Morse
 */
public class A206120 extends ArraySelector {

  /** Construct the sequence. */
  public A206120() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.CONSTANT_NONSINGULAR), 1, 1, n -> new int[] {n, n}, true);
  }
}
