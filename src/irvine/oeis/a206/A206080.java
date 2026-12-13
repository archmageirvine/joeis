package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206080
 * @author Gregory Morse
 */
public class A206080 extends ArraySelector {

  /** Construct the sequence. */
  public A206080() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.ONE), 1, 1, n -> new int[] {n, 3}, true);
  }
}
