package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251679
 * @author Gregory Morse
 */
public class A251679 extends ArraySelector {

  /** Construct the sequence. */
  public A251679() {
    super(1, new LocalLineSumArray(1, 3, 3, 3, 0x6b, 0x6b, 0x6b, 0x6b), 3, 3, n -> new int[] {n + 2, 7}, true);
  }
}
