package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205761
 * @author Gregory Morse
 */
public class A205761 extends ArraySelector {

  /** Construct the sequence. */
  public A205761() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.CONSTANT_NONSINGULAR), 1, 1, n -> new int[] {n, 1}, true);
  }
}
