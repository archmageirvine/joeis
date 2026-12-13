package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205760
 * @author Gregory Morse
 */
public class A205760 extends ArraySelector {

  /** Construct the sequence. */
  public A205760() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.CONSTANT_NONSINGULAR), 1, 1, n -> new int[] {n, n}, true);
  }
}
