package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251646
 * @author Gregory Morse
 */
public class A251646 extends ArraySelector {

  /** Construct the sequence. */
  public A251646() {
    super(1, new LocalLineSumArray(1, 3, 3, 4, 0x14a, 0x14a, 0x14a, 0x14a), 3, 3, n -> new int[] {n + 2, 4}, true);
  }
}
