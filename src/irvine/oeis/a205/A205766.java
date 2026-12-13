package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205766
 * @author Gregory Morse
 */
public class A205766 extends ArraySelector {

  /** Construct the sequence. */
  public A205766() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.CONSTANT_NONSINGULAR), 1, 1, n -> new int[] {n, 6}, true);
  }
}
