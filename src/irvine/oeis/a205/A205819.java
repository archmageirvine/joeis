package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205819
 * @author Gregory Morse
 */
public class A205819 extends ArraySelector {

  /** Construct the sequence. */
  public A205819() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.UNBALANCED), 1, 1, n -> new int[] {n, 4}, true);
  }
}
