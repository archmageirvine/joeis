package irvine.oeis.a252;

import irvine.oeis.SparseLocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252285 Number of (n+2)X(n+2) 0..2 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum not equal to 0 1 or 4.
 * @author Gregory Morse
 */
public class A252285 extends ArraySelector {

  /** Construct the sequence. */
  public A252285() {
    super(1, new SparseLocalLineSumArray(1, 1, 1, 3, 0b1101100, 0b1101100, 0b1101100, 0b1101100), 1, n -> new int[] {n + 2, n + 2});
  }
}
