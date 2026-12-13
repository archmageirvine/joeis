package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205739
 * @author Gregory Morse
 */
public class A205739 extends ArraySelector {

  /** Construct the sequence. */
  public A205739() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.HORIZONTAL_EQUAL), 1, 1, n -> new int[] {3, n}, true);
  }
}
