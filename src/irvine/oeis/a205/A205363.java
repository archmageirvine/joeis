package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205363
 * @author Gregory Morse
 */
public class A205363 extends ArraySelector {

  /** Construct the sequence. */
  public A205363() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.CONSTANT), 1, 1, n -> new int[] {n, 1}, true);
  }
}
