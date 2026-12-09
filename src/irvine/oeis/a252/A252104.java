package irvine.oeis.a252;

import irvine.oeis.SparseLocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252104 Number of (n+2)X(7+2) 0..3 arrays with every 3X3 subblock row and column sum equal to 0 3 4 6 or 7 and every 3X3 diagonal and antidiagonal sum not equal to 0 3 4 6 or 7.
 * @author Gregory Morse
 */
public class A252104 extends ArraySelector {

  /** Construct the sequence. */
  public A252104() {
    super(1, new SparseLocalLineSumArray(1, 1, 1, 4, 0b11011001, 0b11011001, 0b1100100110, 0b1100100110), 1, n -> new int[] {n + 2, 9});
  }
}
