package irvine.oeis.a186;

import irvine.oeis.LexicographicWindowArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A186095 Number of (n+2)X10 0..4 arrays with each 3X3 subblock having rows and columns in lexicographically nondecreasing order.
 * @author Gregory Morse
 */
public class A186095 extends ArraySelector {

  /** Construct the sequence. */
  public A186095() {
    super(1, new LexicographicWindowArray(1, 1, 1, 5), 1, n -> new int[] {n + 2, 10});
  }
}
