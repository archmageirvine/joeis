package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205735
 * @author Gregory Morse
 */
public class A205735 extends ArraySelector {

  /** Construct the sequence. */
  public A205735() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.HORIZONTAL_EQUAL), 1, 1, n -> new int[] {n, 7}, true);
  }
}
