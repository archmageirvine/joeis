package irvine.oeis.a250;

import irvine.oeis.MonotoneMaximumWindowArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A250570
 * @author Gregory Morse
 */
public class A250570 extends ArraySelector {

  /** Construct the sequence. */
  public A250570() {
    super(1, new MonotoneMaximumWindowArray(1, 1, 1, 2, 3),
      1, 1, n -> new int[] {n + 2, 6}, true);
  }
}
