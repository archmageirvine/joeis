package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206078
 * @author Gregory Morse
 */
public class A206078 extends ArraySelector {

  /** Construct the sequence. */
  public A206078() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.ONE), 1, 1, n -> new int[] {n, 1}, true);
  }
}
