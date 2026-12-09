package irvine.oeis.a252;

import irvine.oeis.SparseLocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252557 Number of (n+2) X (7+2) 0..3 arrays with every 3 X 3 subblock row and diagonal sum equal to 1 2 4 6 or 7 and every 3 X 3 column and antidiagonal sum not equal to 1 2 4 6 or 7.
 * @author Gregory Morse
 */
public class A252557 extends ArraySelector {

  /** Construct the sequence. */
  public A252557() {
    super(1, new SparseLocalLineSumArray(1, 1, 1, 4, 0b11010110, 0b1100101001, 0b11010110, 0b1100101001), 1, n -> new int[] {n + 2, 9});
  }
}
