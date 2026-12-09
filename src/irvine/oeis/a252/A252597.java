package irvine.oeis.a252;

import irvine.oeis.SparseLocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252597 Number of (n+2)X(n+2) 0..2 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum not equal to 1 2 or 5.
 * @author Gregory Morse
 */
public class A252597 extends ArraySelector {

  /** Construct the sequence. */
  public A252597() {
    super(1, new SparseLocalLineSumArray(1, 1, 1, 3, 0b1011001, 0b1011001, 0b1011001, 0b1011001), 1, n -> new int[] {n + 2, n + 2});
  }
}
