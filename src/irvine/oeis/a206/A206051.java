package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206051
 * @author Gregory Morse
 */
public class A206051 extends ArraySelector {

  /** Construct the sequence. */
  public A206051() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.ONE), 1, 1, n -> new int[] {n, 5}, true);
  }
}
