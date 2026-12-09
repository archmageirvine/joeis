package irvine.oeis.a252;

import irvine.oeis.SparseLocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252621 Number of (6+2)X(n+2) 0..3 arrays with every 3X3 subblock row and diagonal sum equal to 0 3 5 6 or 8 and every 3X3 column and antidiagonal sum not equal to 0 3 5 6 or 8.
 * @author Gregory Morse
 */
public class A252621 extends ArraySelector {

  /** Construct the sequence. */
  public A252621() {
    super(1, new SparseLocalLineSumArray(1, 1, 1, 4, 0b101101001, 0b1010010110, 0b101101001, 0b1010010110), 1, n -> new int[] {8, n + 2});
  }
}
