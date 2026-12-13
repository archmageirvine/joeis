package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205829
 * @author Gregory Morse
 */
public class A205829 extends ArraySelector {

  /** Construct the sequence. */
  public A205829() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.TWO), 1, 1, n -> new int[] {n, 1}, true);
  }
}
