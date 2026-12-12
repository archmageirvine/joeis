package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205834
 * @author Gregory Morse
 */
public class A205834 extends ArraySelector {

  /** Construct the sequence. */
  public A205834() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.TWO), 1, 1, n -> new int[] {n, 6}, true);
  }
}
