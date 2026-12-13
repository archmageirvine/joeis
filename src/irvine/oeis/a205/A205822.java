package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205822
 * @author Gregory Morse
 */
public class A205822 extends ArraySelector {

  /** Construct the sequence. */
  public A205822() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.UNBALANCED), 1, 1, n -> new int[] {n, 7}, true);
  }
}
