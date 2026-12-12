package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205189
 * @author Gregory Morse
 */
public class A205189 extends ArraySelector {

  /** Construct the sequence. */
  public A205189() {
    super(1, new ClockwiseBlockArray(2, ClockwiseBlockArray.Rule.NEIGHBOR_DIFFERENT), 1, 1, n -> new int[] {n, 4}, true);
  }
}
