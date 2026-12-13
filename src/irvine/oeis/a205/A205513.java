package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205513
 * @author Gregory Morse
 */
public class A205513 extends ArraySelector {

  /** Construct the sequence. */
  public A205513() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.NEIGHBOR_DIFFERENT), 1, 1, n -> new int[] {n, 1}, true);
  }
}
