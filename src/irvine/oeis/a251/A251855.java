package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251855
 * @author Gregory Morse
 */
public class A251855 extends ArraySelector {

  /** Construct the sequence. */
  public A251855() {
    super(1, new LocalLineSumArray(1, 3, 3, 4, 0xf, 0xf, 0xf, 0xf), 3, 3, n -> new int[] {n + 2, 4}, true);
  }
}
