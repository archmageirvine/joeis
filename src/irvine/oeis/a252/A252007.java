package irvine.oeis.a252;

import irvine.oeis.array.SparseLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252007 Number of (n+2)X(n+2) 0..3 arrays with every 3X3 subblock row and column sum 1 3 6 or 8 and every diagonal and antidiagonal sum not 1 3 6 or 8.
 * @author Gregory Morse
 */
public class A252007 extends ArraySelector {

  /** Construct the sequence. */
  public A252007() {
    super(1, new SparseLineSumArray(4, 0b101001010, 0b101001010, 0b1010110101, 0b1010110101), 1, n -> new int[] {n, n});
  }
}
