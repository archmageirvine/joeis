package irvine.oeis.a252;

import irvine.oeis.SparseLocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252647 Number of (7+2)X(n+2) 0..3 arrays with every 3X3 subblock row and diagonal sum equal to 0 3 4 6 or 7 and every 3X3 column and antidiagonal sum not equal to 0 3 4 6 or 7.
 * @author Gregory Morse
 */
public class A252647 extends ArraySelector {

  /** Construct the sequence. */
  public A252647() {
    super(1, new SparseLocalLineSumArray(1, 1, 1, 4, 0b11011001, 0b1100100110, 0b11011001, 0b1100100110), 1, n -> new int[] {9, n + 2});
  }
}
