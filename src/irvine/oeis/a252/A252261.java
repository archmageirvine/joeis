package irvine.oeis.a252;

import irvine.oeis.array.SparseLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252261 Number of (n+2)X(n+2) 0..3 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum not equal to 2 3 4 6 or 7.
 * @author Gregory Morse
 */
public class A252261 extends ArraySelector {

  /** Construct the sequence. */
  public A252261() {
    super(1, new SparseLineSumArray(4, 0b1100100011, 0b1100100011, 0b1100100011, 0b1100100011), 1, n -> new int[] {n, n});
  }
}
