package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205190
 * @author Gregory Morse
 */
public class A205190 extends ArraySelector {

  /** Construct the sequence. */
  public A205190() {
    super(1, new ClockwiseBlockArray(2, ClockwiseBlockArray.Rule.NEIGHBOR_DIFFERENT), 1, 1, n -> new int[] {n, 5}, true);
  }
}
