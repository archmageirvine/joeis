package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206006
 * @author Gregory Morse
 */
public class A206006 extends ArraySelector {

  /** Construct the sequence. */
  public A206006() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.ONE_NONSINGULAR), 1, 1, n -> new int[] {n, 4}, true);
  }
}
