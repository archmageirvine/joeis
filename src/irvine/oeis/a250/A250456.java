package irvine.oeis.a250;

import irvine.oeis.MonotoneMaximumWindowArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A250456 Number of (n+2)X(2+2) 0..2 arrays with nondecreasing maximum of every three consecutive values in every row and column.
 * @author Gregory Morse
 */
public class A250456 extends ArraySelector {

  /** Construct the sequence. */
  public A250456() {
    super(1, new MonotoneMaximumWindowArray(1, 1, 1, 3, 3),
      1, 1, n -> new int[] {n + 2, 4}, true);
  }
}
