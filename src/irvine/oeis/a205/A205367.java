package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205367
 * @author Gregory Morse
 */
public class A205367 extends ArraySelector {

  /** Construct the sequence. */
  public A205367() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.CONSTANT), 1, 1, n -> new int[] {n, 5}, true);
  }
}
