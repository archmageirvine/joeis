package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206016
 * @author Gregory Morse
 */
public class A206016 extends ArraySelector {

  /** Construct the sequence. */
  public A206016() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.UNBALANCED), 1, 1, n -> new int[] {n, 3}, true);
  }
}
