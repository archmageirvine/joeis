package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205908
 * @author Gregory Morse
 */
public class A205908 extends ArraySelector {

  /** Construct the sequence. */
  public A205908() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.CONSTANT), 1, 1, n -> new int[] {n, 7}, true);
  }
}
