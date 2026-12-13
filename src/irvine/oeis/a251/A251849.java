package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251849
 * @author Gregory Morse
 */
public class A251849 extends ArraySelector {

  /** Construct the sequence. */
  public A251849() {
    super(1, new LocalLineSumArray(1, 3, 3, 4, 0xac, 0xac, 0xac, 0xac), 3, 3, n -> new int[] {n + 2, 6}, true);
  }
}
