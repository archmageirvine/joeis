package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205516
 * @author Gregory Morse
 */
public class A205516 extends ArraySelector {

  /** Construct the sequence. */
  public A205516() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.NEIGHBOR_DIFFERENT), 1, 1, n -> new int[] {n, 4}, true);
  }
}
