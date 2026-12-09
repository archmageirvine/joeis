package irvine.oeis.a186;

import irvine.oeis.LexicographicWindowArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A186908 Number of (n+2) X 4 0..6 arrays with each 3 X 3 subblock having rows and columns in lexicographically nondecreasing order.
 * @author Gregory Morse
 */
public class A186908 extends ArraySelector {

  /** Construct the sequence. */
  public A186908() {
    super(1, new LexicographicWindowArray(1, 1, 1, 7), 1, n -> new int[] {n + 2, 4});
  }
}
