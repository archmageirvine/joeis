package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205905
 * @author Gregory Morse
 */
public class A205905 extends ArraySelector {

  /** Construct the sequence. */
  public A205905() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.CONSTANT), 1, 1, n -> new int[] {n, 4}, true);
  }
}
