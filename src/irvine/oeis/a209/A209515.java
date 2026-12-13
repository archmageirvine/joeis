package irvine.oeis.a209;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209515
 * @author Gregory Morse
 */
public class A209515 extends ArraySelector {

  /** Construct the sequence. */
  public A209515() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.BALANCED), 1, 1, n -> new int[] {n, 6}, true);
  }
}
