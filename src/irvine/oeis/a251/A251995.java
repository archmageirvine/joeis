package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251995
 * @author Gregory Morse
 */
public class A251995 extends ArraySelector {

  /** Construct the sequence. */
  public A251995() {
    super(1, new LocalLineSumArray(1, 3, 3, 4, 0x34b, 0x34b, 0x34b, 0x34b), 3, 3, n -> new int[] {n + 2, 5}, true);
  }
}
