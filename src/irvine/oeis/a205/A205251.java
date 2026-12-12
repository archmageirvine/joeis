package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205251
 * @author Gregory Morse
 */
public class A205251 extends ArraySelector {

  /** Construct the sequence. */
  public A205251() {
    super(1, new ClockwiseBlockArray(2, ClockwiseBlockArray.Rule.CONSTANT), 1, 1, n -> new int[] {n, 4}, true);
  }
}
