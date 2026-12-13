package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251854
 * @author Gregory Morse
 */
public class A251854 extends ArraySelector {

  /** Construct the sequence. */
  public A251854() {
    super(1, new LocalLineSumArray(1, 3, 3, 4, 0xf, 0xf, 0xf, 0xf), 3, 3, n -> new int[] {n + 2, 3}, true);
  }
}
