package irvine.oeis.a250;

import irvine.oeis.MonotoneMaximumWindowArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A250457
 * @author Gregory Morse
 */
public class A250457 extends ArraySelector {

  /** Construct the sequence. */
  public A250457() {
    super(1, new MonotoneMaximumWindowArray(1, 1, 1, 3, 3),
      1, 1, n -> new int[] {n + 2, 5}, true);
  }
}
