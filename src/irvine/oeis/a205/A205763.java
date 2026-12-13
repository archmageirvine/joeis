package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205763
 * @author Gregory Morse
 */
public class A205763 extends ArraySelector {

  /** Construct the sequence. */
  public A205763() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.CONSTANT_NONSINGULAR), 1, 1, n -> new int[] {n, 3}, true);
  }
}
