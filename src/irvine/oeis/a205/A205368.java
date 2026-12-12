package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205368
 * @author Gregory Morse
 */
public class A205368 extends ArraySelector {

  /** Construct the sequence. */
  public A205368() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.CONSTANT), 1, 1, n -> new int[] {n, 6}, true);
  }
}
