package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251993
 * @author Gregory Morse
 */
public class A251993 extends ArraySelector {

  /** Construct the sequence. */
  public A251993() {
    super(1, new LocalLineSumArray(1, 3, 3, 4, 0x34b, 0x34b, 0x34b, 0x34b), 3, 3, n -> new int[] {n + 2, 3}, true);
  }
}
