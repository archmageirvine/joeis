package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205461
 * @author Gregory Morse
 */
public class A205461 extends ArraySelector {

  /** Construct the sequence. */
  public A205461() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.NEIGHBOR_DIFFERENT), 1, 1, n -> new int[] {n, 3}, true);
  }
}
