package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206315
 * @author Gregory Morse
 */
public class A206315 extends ArraySelector {

  /** Construct the sequence. */
  public A206315() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.TWO_NONSINGULAR), 1, 1, n -> new int[] {n, 5}, true);
  }
}
