package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205816
 * @author Gregory Morse
 */
public class A205816 extends ArraySelector {

  /** Construct the sequence. */
  public A205816() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.UNBALANCED), 1, 1, n -> new int[] {n, n}, true);
  }
}
