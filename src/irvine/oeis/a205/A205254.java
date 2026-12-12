package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205254
 * @author Gregory Morse
 */
public class A205254 extends ArraySelector {

  /** Construct the sequence. */
  public A205254() {
    super(1, new ClockwiseBlockArray(2, ClockwiseBlockArray.Rule.CONSTANT), 1, 1, n -> new int[] {n, 7}, true);
  }
}
