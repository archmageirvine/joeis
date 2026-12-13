package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205910
 * @author Gregory Morse
 */
public class A205910 extends ArraySelector {

  /** Construct the sequence. */
  public A205910() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.HORIZONTAL_VERTICAL_EQUAL), 1, 1, n -> new int[] {n, n}, true);
  }
}
