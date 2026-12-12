package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251906
 * @author Gregory Morse
 */
public class A251906 extends ArraySelector {

  /** Construct the sequence. */
  public A251906() {
    super(1, new LocalLineSumArray(1, 3, 3, 4, 0x3cf, 0x3cf, 0x3cf, 0x3cf), 3, 3, n -> new int[] {n + 2, 3}, true);
  }
}
