package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205462
 * @author Gregory Morse
 */
public class A205462 extends ArraySelector {

  /** Construct the sequence. */
  public A205462() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.NEIGHBOR_DIFFERENT), 1, 1, n -> new int[] {n, 4}, true);
  }
}
