package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205937
 * @author Gregory Morse
 */
public class A205937 extends ArraySelector {

  /** Construct the sequence. */
  public A205937() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.CROSS_DIFFERENT), 1, 1, n -> new int[] {n, 1}, true);
  }
}
