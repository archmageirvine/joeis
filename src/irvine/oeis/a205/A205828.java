package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205828
 * @author Gregory Morse
 */
public class A205828 extends ArraySelector {

  /** Construct the sequence. */
  public A205828() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.TWO), 1, 1, n -> new int[] {n, n}, true);
  }
}
