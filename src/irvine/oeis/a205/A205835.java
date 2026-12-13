package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205835
 * @author Gregory Morse
 */
public class A205835 extends ArraySelector {

  /** Construct the sequence. */
  public A205835() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.TWO), 1, 1, n -> new int[] {n, 7}, true);
  }
}
