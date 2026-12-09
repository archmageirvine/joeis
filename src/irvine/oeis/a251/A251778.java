package irvine.oeis.a251;

import irvine.oeis.SparseLocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251778 Number of (n+2) X (7+2) 0..3 arrays with every 3 X 3 subblock row and column sum 3 or 6 and every diagonal and antidiagonal sum not 3 or 6.
 * @author Gregory Morse
 */
public class A251778 extends ArraySelector {

  /** Construct the sequence. */
  public A251778() {
    super(1, new SparseLocalLineSumArray(1, 1, 1, 4, 0b1001000, 0b1001000, 0b1110110111, 0b1110110111), 1, n -> new int[] {n + 2, 9});
  }
}
