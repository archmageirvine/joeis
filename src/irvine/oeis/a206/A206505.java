package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206505
 * @author Gregory Morse
 */
public class A206505 extends ArraySelector {

  /** Construct the sequence. */
  public A206505() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.MONOTONE), 1, 1, n -> new int[] {n, 1}, true);
  }
}
