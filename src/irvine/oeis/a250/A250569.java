package irvine.oeis.a250;

import irvine.oeis.MonotoneMaximumWindowArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A250569
 * @author Gregory Morse
 */
public class A250569 extends ArraySelector {

  /** Construct the sequence. */
  public A250569() {
    super(1, new MonotoneMaximumWindowArray(1, 1, 1, 2, 3),
      1, 1, n -> new int[] {n + 2, 5}, true);
  }
}
