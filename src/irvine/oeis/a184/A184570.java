package irvine.oeis.a184;

import irvine.oeis.LexicographicWindowArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A184570 Number of (n+2)X7 0..3 arrays with each 3X3 subblock having rows and columns in lexicographically nondecreasing order.
 * @author Gregory Morse
 */
public class A184570 extends ArraySelector {

  /** Construct the sequence. */
  public A184570() {
    super(1, new LexicographicWindowArray(1, 1, 1, 4), 1, n -> new int[] {n + 2, 7});
  }
}
