package irvine.oeis.a251;

import irvine.oeis.SparseLocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251980 Number of (n+2)X(5+2) 0..3 arrays with every 3X3 subblock row and column sum not 0 1 2 7 8 or 9 and every diagonal and antidiagonal sum 0 1 2 7 8 or 9.
 * @author Gregory Morse
 */
public class A251980 extends ArraySelector {

  /** Construct the sequence. */
  public A251980() {
    super(1, new SparseLocalLineSumArray(1, 1, 1, 4, 0b1111000, 0b1111000, 0b1110000111, 0b1110000111), 1, n -> new int[] {n + 2, 7});
  }
}
