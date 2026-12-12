package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251987
 * @author Gregory Morse
 */
public class A251987 extends ArraySelector {

  /** Construct the sequence. */
  public A251987() {
    super(1, new LocalLineSumArray(1, 3, 3, 3, 0x5d, 0x5d, 0x5d, 0x5d), 3, 3, n -> new int[] {n + 2, 5}, true);
  }
}
