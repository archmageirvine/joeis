package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206121
 * @author Gregory Morse
 */
public class A206121 extends ArraySelector {

  /** Construct the sequence. */
  public A206121() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.CONSTANT_NONSINGULAR), 1, 1, n -> new int[] {n, 1}, true);
  }
}
