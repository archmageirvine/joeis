package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205831
 * @author Gregory Morse
 */
public class A205831 extends ArraySelector {

  /** Construct the sequence. */
  public A205831() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.TWO), 1, 1, n -> new int[] {n, 3}, true);
  }
}
