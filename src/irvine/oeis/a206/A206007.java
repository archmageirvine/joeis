package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206007
 * @author Gregory Morse
 */
public class A206007 extends ArraySelector {

  /** Construct the sequence. */
  public A206007() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.ONE_NONSINGULAR), 1, 1, n -> new int[] {n, 5}, true);
  }
}
