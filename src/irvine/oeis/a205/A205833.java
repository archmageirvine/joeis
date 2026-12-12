package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205833
 * @author Gregory Morse
 */
public class A205833 extends ArraySelector {

  /** Construct the sequence. */
  public A205833() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.TWO), 1, 1, n -> new int[] {n, 5}, true);
  }
}
