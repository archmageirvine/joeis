package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205465
 * @author Gregory Morse
 */
public class A205465 extends ArraySelector {

  /** Construct the sequence. */
  public A205465() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.NEIGHBOR_DIFFERENT), 1, 1, n -> new int[] {n, 7}, true);
  }
}
