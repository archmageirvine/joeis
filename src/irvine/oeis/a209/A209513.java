package irvine.oeis.a209;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209513
 * @author Gregory Morse
 */
public class A209513 extends ArraySelector {

  /** Construct the sequence. */
  public A209513() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.BALANCED), 1, 1, n -> new int[] {n, 4}, true);
  }
}
