package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206189
 * @author Gregory Morse
 */
public class A206189 extends ArraySelector {

  /** Construct the sequence. */
  public A206189() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.TWO), 1, 1, n -> new int[] {n, n}, true);
  }
}
