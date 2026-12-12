package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206191
 * @author Gregory Morse
 */
public class A206191 extends ArraySelector {

  /** Construct the sequence. */
  public A206191() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.TWO), 1, 1, n -> new int[] {n, 2}, true);
  }
}
