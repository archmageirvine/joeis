package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206312
 * @author Gregory Morse
 */
public class A206312 extends ArraySelector {

  /** Construct the sequence. */
  public A206312() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.TWO_NONSINGULAR), 1, 1, n -> new int[] {n, 2}, true);
  }
}
