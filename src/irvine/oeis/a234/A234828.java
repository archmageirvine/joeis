package irvine.oeis.a234;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234828
 * @author Gregory Morse
 */
public class A234828 extends ArraySelector {

  /** Construct the sequence. */
  public A234828() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.AT_MOST_REVERSE), 1, 1, n -> new int[] {n, 4}, true);
  }
}
