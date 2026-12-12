package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205918
 * @author Gregory Morse
 */
public class A205918 extends ArraySelector {

  /** Construct the sequence. */
  public A205918() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.ONE_NONSINGULAR), 1, 1, n -> new int[] {n, n}, true);
  }
}
