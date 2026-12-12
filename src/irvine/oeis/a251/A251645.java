package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251645
 * @author Gregory Morse
 */
public class A251645 extends ArraySelector {

  /** Construct the sequence. */
  public A251645() {
    super(1, new LocalLineSumArray(1, 3, 3, 4, 0x14a, 0x14a, 0x14a, 0x14a), 3, 3, n -> new int[] {n + 2, 3}, true);
  }
}
