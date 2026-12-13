package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205995
 * @author Gregory Morse
 */
public class A205995 extends ArraySelector {

  /** Construct the sequence. */
  public A205995() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.TWO_NONSINGULAR), 1, 1, n -> new int[] {n, 5}, true);
  }
}
