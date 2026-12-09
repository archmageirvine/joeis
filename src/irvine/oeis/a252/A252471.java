package irvine.oeis.a252;

import irvine.oeis.SparseLocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252471 Number of (n+2)X(6+2) 0..3 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum not equal to 0 3 5 6 or 8.
 * @author Gregory Morse
 */
public class A252471 extends ArraySelector {

  /** Construct the sequence. */
  public A252471() {
    super(1, new SparseLocalLineSumArray(1, 1, 1, 4, 0b1010010110, 0b1010010110, 0b1010010110, 0b1010010110), 1, n -> new int[] {n + 2, 8});
  }
}
