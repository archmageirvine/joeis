package irvine.oeis.a252;

import irvine.oeis.SparseLocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252556 Number of (n+2)X(6+2) 0..3 arrays with every 3X3 subblock row and diagonal sum equal to 1 2 4 6 or 7 and every 3X3 column and antidiagonal sum not equal to 1 2 4 6 or 7.
 * @author Gregory Morse
 */
public class A252556 extends ArraySelector {

  /** Construct the sequence. */
  public A252556() {
    super(1, new SparseLocalLineSumArray(1, 1, 1, 4, 0b11010110, 0b1100101001, 0b11010110, 0b1100101001), 1, n -> new int[] {n + 2, 8});
  }
}
