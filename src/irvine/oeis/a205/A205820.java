package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205820
 * @author Gregory Morse
 */
public class A205820 extends ArraySelector {

  /** Construct the sequence. */
  public A205820() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.UNBALANCED), 1, 1, n -> new int[] {n, 5}, true);
  }
}
