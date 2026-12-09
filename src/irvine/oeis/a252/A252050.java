package irvine.oeis.a252;

import irvine.oeis.SparseLocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252050 Number of (n+2) X (5+2) 0..3 arrays with every 3 X 3 subblock row and column sum not 1 3 6 or 8 and every diagonal and antidiagonal sum 1 3 6 or 8.
 * @author Gregory Morse
 */
public class A252050 extends ArraySelector {

  /** Construct the sequence. */
  public A252050() {
    super(1, new SparseLocalLineSumArray(1, 1, 1, 4, 0b1010110101, 0b1010110101, 0b101001010, 0b101001010), 1, n -> new int[] {n + 2, 7});
  }
}
