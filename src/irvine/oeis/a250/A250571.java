package irvine.oeis.a250;

import irvine.oeis.MonotoneMaximumWindowArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A250571 Number of (n+2)X(5+2) 0..1 arrays with nondecreasing maximum of every three consecutive values in every row and column.
 * @author Gregory Morse
 */
public class A250571 extends ArraySelector {

  /** Construct the sequence. */
  public A250571() {
    super(1, new MonotoneMaximumWindowArray(1, 1, 1, 2, 3),
      1, 1, n -> new int[] {n + 2, 7}, true);
  }
}
