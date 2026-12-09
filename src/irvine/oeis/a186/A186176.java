package irvine.oeis.a186;

import irvine.oeis.LexicographicWindowArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A186176 Number of (n+2)X7 0..5 arrays with each 3X3 subblock having rows and columns in lexicographically nondecreasing order.
 * @author Gregory Morse
 */
public class A186176 extends ArraySelector {

  /** Construct the sequence. */
  public A186176() {
    super(1, new LexicographicWindowArray(1, 1, 1, 6), 1, n -> new int[] {n + 2, 7});
  }
}
