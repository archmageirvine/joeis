package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251911
 * @author Gregory Morse
 */
public class A251911 extends ArraySelector {

  /** Construct the sequence. */
  public A251911() {
    super(1, new LocalLineSumArray(1, 3, 3, 4, 0x37b, 0x37b, 0x37b, 0x37b), 3, 3, n -> new int[] {n + 2, 4}, true);
  }
}
