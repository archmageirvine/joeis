package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205818
 * @author Gregory Morse
 */
public class A205818 extends ArraySelector {

  /** Construct the sequence. */
  public A205818() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.UNBALANCED), 1, 1, n -> new int[] {n, 3}, true);
  }
}
