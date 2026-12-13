package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205731
 * @author Gregory Morse
 */
public class A205731 extends ArraySelector {

  /** Construct the sequence. */
  public A205731() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.HORIZONTAL_EQUAL), 1, 1, n -> new int[] {n, 3}, true);
  }
}
