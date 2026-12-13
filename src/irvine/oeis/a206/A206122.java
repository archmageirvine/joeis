package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206122
 * @author Gregory Morse
 */
public class A206122 extends ArraySelector {

  /** Construct the sequence. */
  public A206122() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.CONSTANT_NONSINGULAR), 1, 1, n -> new int[] {n, 2}, true);
  }
}
