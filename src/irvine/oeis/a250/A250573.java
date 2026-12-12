package irvine.oeis.a250;

import irvine.oeis.MonotoneMaximumWindowArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A250573
 * @author Gregory Morse
 */
public class A250573 extends ArraySelector {

  /** Construct the sequence. */
  public A250573() {
    super(1, new MonotoneMaximumWindowArray(1, 1, 1, 2, 3),
      1, 1, n -> new int[] {n + 2, 9}, true);
  }
}
