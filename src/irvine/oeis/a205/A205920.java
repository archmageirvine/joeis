package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205920
 * @author Gregory Morse
 */
public class A205920 extends ArraySelector {

  /** Construct the sequence. */
  public A205920() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.ONE_NONSINGULAR), 1, 1, n -> new int[] {n, 2}, true);
  }
}
