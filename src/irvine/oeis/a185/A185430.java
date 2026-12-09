package irvine.oeis.a185;

import irvine.oeis.LexicographicWindowArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A185430 Number of (n+2)X6 0..7 arrays with each 3X3 subblock having rows and columns in lexicographically nondecreasing order.
 * @author Gregory Morse
 */
public class A185430 extends ArraySelector {

  /** Construct the sequence. */
  public A185430() {
    super(1, new LexicographicWindowArray(1, 1, 1, 8), 1, n -> new int[] {n + 2, 6});
  }
}
