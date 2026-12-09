package irvine.oeis.a251;

import irvine.oeis.SparseLocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251827 Number of (n+2)X(6+2) 0..3 arrays with every 3X3 subblock row and column sum not 3 or 6 and every diagonal and antidiagonal sum 3 or 6.
 * @author Gregory Morse
 */
public class A251827 extends ArraySelector {

  /** Construct the sequence. */
  public A251827() {
    super(1, new SparseLocalLineSumArray(1, 1, 1, 4, 0b1110110111, 0b1110110111, 0b1001000, 0b1001000), 1, n -> new int[] {n + 2, 8});
  }
}
