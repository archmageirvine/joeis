package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205742
 * @author Gregory Morse
 */
public class A205742 extends ArraySelector {

  /** Construct the sequence. */
  public A205742() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.HORIZONTAL_EQUAL), 1, 1, n -> new int[] {6, n}, true);
  }
}
