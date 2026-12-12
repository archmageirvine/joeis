package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205992
 * @author Gregory Morse
 */
public class A205992 extends ArraySelector {

  /** Construct the sequence. */
  public A205992() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.TWO_NONSINGULAR), 1, 1, n -> new int[] {n, 2}, true);
  }
}
