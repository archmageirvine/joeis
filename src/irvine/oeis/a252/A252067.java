package irvine.oeis.a252;

import irvine.oeis.array.SparseLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252067 Number of (n+2)X(n+2) 0..2 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum not equal to 0 3 or 4.
 * @author Gregory Morse
 */
public class A252067 extends ArraySelector {

  /** Construct the sequence. */
  public A252067() {
    super(1, new SparseLineSumArray(3, 0b1100110, 0b1100110, 0b1100110, 0b1100110), 1, n -> new int[] {n, n});
  }
}
