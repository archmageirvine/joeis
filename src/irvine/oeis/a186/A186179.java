package irvine.oeis.a186;

import irvine.oeis.LexicographicWindowArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A186179 Number of (n+2)X10 0..5 arrays with each 3X3 subblock having rows and columns in lexicographically nondecreasing order.
 * @author Gregory Morse
 */
public class A186179 extends ArraySelector {

  /** Construct the sequence. */
  public A186179() {
    super(1, new LexicographicWindowArray(1, 1, 1, 6), 1, n -> new int[] {n + 2, 10});
  }
}
