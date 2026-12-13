package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205903
 * @author Gregory Morse
 */
public class A205903 extends ArraySelector {

  /** Construct the sequence. */
  public A205903() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.CONSTANT), 1, 1, n -> new int[] {n, 2}, true);
  }
}
