package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205655
 * @author Gregory Morse
 */
public class A205655 extends ArraySelector {

  /** Construct the sequence. */
  public A205655() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.HORIZONTAL_EQUAL), 1, 1, n -> new int[] {n, 4}, true);
  }
}
