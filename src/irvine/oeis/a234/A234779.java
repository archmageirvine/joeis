package irvine.oeis.a234;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234779
 * @author Gregory Morse
 */
public class A234779 extends ArraySelector {

  /** Construct the sequence. */
  public A234779() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.BALANCED_UNEQUAL), 1, 1, n -> new int[] {n, 1}, true);
  }
}
