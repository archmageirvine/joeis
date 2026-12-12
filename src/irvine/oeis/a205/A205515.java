package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205515
 * @author Gregory Morse
 */
public class A205515 extends ArraySelector {

  /** Construct the sequence. */
  public A205515() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.NEIGHBOR_DIFFERENT), 1, 1, n -> new int[] {n, 3}, true);
  }
}
