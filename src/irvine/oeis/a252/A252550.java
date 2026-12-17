package irvine.oeis.a252;

import irvine.oeis.array.SparseLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252550 Number of (n+2)X(n+2) 0..3 arrays with every 3X3 subblock row and diagonal sum equal to 1 2 4 6 or 7 and every 3X3 column and antidiagonal sum not equal to 1 2 4 6 or 7.
 * @author Gregory Morse
 */
public class A252550 extends ArraySelector {

  /** Construct the sequence. */
  public A252550() {
    super(1, new SparseLineSumArray(4, 0b11010110, 0b1100101001, 0b11010110, 0b1100101001), 1, n -> new int[] {n, n});
  }
}
