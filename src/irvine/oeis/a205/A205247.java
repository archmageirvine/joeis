package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205247
 * @author Gregory Morse
 */
public class A205247 extends ArraySelector {

  /** Construct the sequence. */
  public A205247() {
    super(1, new ClockwiseBlockArray(2, ClockwiseBlockArray.Rule.CONSTANT), 1, 1, n -> new int[] {n, n}, true);
  }
}
