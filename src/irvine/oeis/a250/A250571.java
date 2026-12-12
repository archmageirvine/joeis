package irvine.oeis.a250;

import irvine.oeis.MonotoneMaximumWindowArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A250571
 * @author Gregory Morse
 */
public class A250571 extends ArraySelector {

  /** Construct the sequence. */
  public A250571() {
    super(1, new MonotoneMaximumWindowArray(1, 1, 1, 2, 3),
      1, 1, n -> new int[] {n + 2, 7}, true);
  }
}
